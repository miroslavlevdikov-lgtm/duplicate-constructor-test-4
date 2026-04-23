package danishecom.nordic.home.di

import danishecom.nordic.home.data.datastore.DNHMEOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { DNHMEOnboardingPrefs(androidContext()) }
}