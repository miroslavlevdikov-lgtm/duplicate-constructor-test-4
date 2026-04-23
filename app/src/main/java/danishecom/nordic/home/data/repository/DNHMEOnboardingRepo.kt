package danishecom.nordic.home.data.repository

import danishecom.nordic.home.data.datastore.DNHMEOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class DNHMEOnboardingRepo(
    private val dnhmeOnboardingStoreManager: DNHMEOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return dnhmeOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            dnhmeOnboardingStoreManager.setOnboardedState(state)
        }
    }
}