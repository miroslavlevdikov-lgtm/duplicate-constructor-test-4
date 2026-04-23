package danishecom.nordic.home

import android.app.Application
import danishecom.nordic.home.di.dataModule
import danishecom.nordic.home.di.dispatcherModule
import danishecom.nordic.home.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class DNHMEApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@DNHMEApplication)
            modules(appModules)
        }
    }
}