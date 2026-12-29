package ru.bedrockvoice.app

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(15, 17, 24)
        window.navigationBarColor = Color.rgb(15, 17, 24)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(Color.rgb(15, 17, 24))
        }

        val title = TextView(this).apply {
            text = "UnchartedVoice"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val server = TextView(this).apply {
            text = "Uncharted.mcbe.in"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        val status = TextView(this).apply {
            text = "Голосовой сервер ещё не настроен"
            textSize = 14f
            setTextColor(Color.rgb(255, 190, 90))
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }
        val connect = Button(this).apply {
            text = "Подключиться"
            isAllCaps = false
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                    status.text = "Разреши отображение поверх других приложений, затем нажми ещё раз"
                } else {
                    startService(Intent(this@MainActivity, OverlayService::class.java))
                    status.text = "Плавающая кнопка запущена. Голосовой сервер ещё не подключён."
                }
            }
        }
        val note = TextView(this).apply {
            text = "Это первая тестовая сборка. Передача голоса и подключение к игрокам будут добавлены после настройки голосового транспорта и серверной интеграции."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 28, 8, 0)
        }

        layout.addView(title)
        layout.addView(server)
        layout.addView(status)
        layout.addView(connect)
        layout.addView(note)
        setContentView(layout)
    }
}
