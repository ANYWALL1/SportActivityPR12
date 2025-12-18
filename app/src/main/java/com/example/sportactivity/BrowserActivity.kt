package com.example.sportactivity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.sportactivity.databinding.ActivityBrowserBinding

class BrowserActivity : AppCompatActivity() {
    private lateinit var bindingClass: ActivityBrowserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingClass = ActivityBrowserBinding.inflate(layoutInflater)
        setContentView(bindingClass.root)

        // Получаем доступ к WebView
        val myWebView = bindingClass.wbViewas

        // Настройки, чтобы ссылки открывались внутри приложения
        myWebView.webViewClient = WebViewClient()
        myWebView.settings.javaScriptEnabled = true

        // Загружаем Google Карты (как на скриншоте 3)
        myWebView.loadUrl("https://www.google.com/maps")
    }
}