package com.example.tvdash

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.KeyEvent
import android.view.WindowManager
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {

    // Адрес страницы дашборда (Cloudflare Pages / GitHub Pages). При необходимости поменяйте.
    private val pageUrl = "https://tv-dashboard.pages.dev/"

    private val views = listOf("all", "bus", "plan", "info")
    private var current = 0
    private lateinit var web: WebView
    private var started = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        web = WebView(this)
        web.setBackgroundColor(Color.BLACK)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.cacheMode = WebSettings.LOAD_NO_CACHE
        web.webViewClient = WebViewClient()
        setContentView(web)
        web.loadUrl(pageUrl)
        started = true
    }

    override fun onRestart() {
        super.onRestart()
        // при возврате в приложение обновить данные
        web.reload()
    }

    private fun go(i: Int) {
        current = (i + views.size) % views.size
        web.evaluateJavascript("setView('${views[current]}')", null)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        when (keyCode) {
            KeyEvent.KEYCODE_PROG_RED -> go(0)
            KeyEvent.KEYCODE_PROG_GREEN -> go(1)
            KeyEvent.KEYCODE_PROG_YELLOW -> go(2)
            KeyEvent.KEYCODE_PROG_BLUE -> go(3)
            KeyEvent.KEYCODE_DPAD_RIGHT -> go(current + 1)
            KeyEvent.KEYCODE_DPAD_LEFT -> go(current - 1)
            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> web.reload()
            else -> return super.onKeyDown(keyCode, event)
        }
        return true
    }
}
