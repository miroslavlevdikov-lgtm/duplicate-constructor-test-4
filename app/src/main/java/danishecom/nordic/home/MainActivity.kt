package danishecom.nordic.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import danishecom.nordic.home.ui.composable.approot.AppRoot
import danishecom.nordic.home.ui.theme.DNHMEPrimary
import danishecom.nordic.home.ui.theme.ProductAppDNHMETheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(DNHMEPrimary.toArgb()))
        setContent {
            ProductAppDNHMETheme {
                AppRoot()
            }
        }
    }
}