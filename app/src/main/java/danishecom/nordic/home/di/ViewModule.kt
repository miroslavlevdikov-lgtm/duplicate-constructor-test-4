package danishecom.nordic.home.di

import danishecom.nordic.home.ui.viewmodel.AppViewModel
import danishecom.nordic.home.ui.viewmodel.CartViewModel
import danishecom.nordic.home.ui.viewmodel.CheckoutViewModel
import danishecom.nordic.home.ui.viewmodel.DNHMEOnboardingVM
import danishecom.nordic.home.ui.viewmodel.OrderViewModel
import danishecom.nordic.home.ui.viewmodel.ProductDetailsViewModel
import danishecom.nordic.home.ui.viewmodel.ProductViewModel
import danishecom.nordic.home.ui.viewmodel.DNHMESplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        DNHMESplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        DNHMEOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}