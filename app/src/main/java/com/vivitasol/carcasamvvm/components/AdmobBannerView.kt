package com.vivitasol.carcasamvvm.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

/**
 * Componente Composable para mostrar un banner de AdMob.
 *
 * @param modifier Modificador para personalizar el layout.
 */
@Composable
fun AdmobBannerView(modifier: Modifier = Modifier) {
    // Usamos AndroidView para embeber una Vista de Android (AdView) dentro de Compose.
    AndroidView(
        modifier = modifier.fillMaxWidth(),
        factory = { context ->
            // Creamos la AdView programáticamente
            AdView(context).apply {
                // Establecemos el tamaño del banner. ADAPTIVE_BANNER se ajusta al ancho de la pantalla.
                setAdSize(AdSize.BANNER)

                // ID del bloque de anuncios.
                // IMPORTANTE: USA ESTE ID DE PRUEBA DURANTE EL DESARROLLO.
                adUnitId = "ca-app-pub-3940256099942544/6300978111"

                // Creamos una solicitud de anuncio y la cargamos en la AdView.
                val adRequest = AdRequest.Builder().build()
                loadAd(adRequest)
            }
        }
    )
}
