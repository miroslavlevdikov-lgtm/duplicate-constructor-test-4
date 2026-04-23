package danishecom.nordic.home.di

import danishecom.nordic.home.data.repository.CartRepository
import danishecom.nordic.home.data.repository.DNHMEOnboardingRepo
import danishecom.nordic.home.data.repository.OrderRepository
import danishecom.nordic.home.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        DNHMEOnboardingRepo(
            dnhmeOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}