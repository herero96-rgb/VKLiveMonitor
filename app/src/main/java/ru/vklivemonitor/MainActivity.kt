
package ru.vklivemonitor

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var webView: WebView
    private lateinit var status: TextView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 8)
        }

        val title = TextView(this).apply {
            text = "VK LIVE MONITOR"
            textSize = 22f
        }

        status = TextView(this).apply {
            text = "Статус: запуск"
            textSize = 14f
        }

        val reload = Button(this).apply {
            text = "Перезагрузить VK Live"
            setOnClickListener {
                webView.reload()
            }
        }

        webView = WebView(this).apply {

            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadsImagesAutomatically = true
            settings.mediaPlaybackRequiresUserGesture = true

            CookieManager.getInstance().setAcceptCookie(true)

            webChromeClient = WebChromeClient()

            webViewClient = object : WebViewClient() {

                override fun onPageStarted(
                    view: WebView?,
                    url: String?,
                    favicon: android.graphics.Bitmap?
                ) {
                    status.text = "Статус: загрузка"
                }

                override fun onPageFinished(
                    view: WebView?,
                    url: String?
                ) {
                    status.text = "Статус: страница загружена"
                }
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(reload)

        layout.addView(
            webView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(layout)

        if (savedInstanceState == null) {
            webView.loadUrl("https://live.vkvideo.ru/")
        } else {
            webView.restoreState(savedInstanceState)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        webView.stopLoading()
        webView.destroy()
        super.onDestroy()
    }
}
