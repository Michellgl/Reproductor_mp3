package com.example.miappmp3

import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.miWebView)

        // 1. Configuraciones súper importantes para que tu reproductor de música funcione
        val webSettings: WebSettings = webView.settings
        webSettings.javaScriptEnabled = true // Activa tu código Javascript
        webSettings.domStorageEnabled = true // Permite guardar datos temporales (necesario para el reproductor)
        webSettings.mediaPlaybackRequiresUserGesture = false // Permite que la música cambie sola sin que el usuario toque la pantalla

        // 2. Obliga a que los enlaces se abran DENTRO de tu app y no en el Google Chrome del celular
        webView.webViewClient = WebViewClient()

        // 3. ¡Tu URL de Hostinger!
        webView.loadUrl("https://greenyellow-cobra-202222.hostingersite.com/MP3/public/index.php/login")

        // 4. Configurar el botón físico "Atrás" del celular
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Si el usuario puede regresar a una página anterior en tu app, regresa.
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    // Si ya está en la pantalla principal, cierra la app.
                    finish()
                }
            }
        })
    }
}