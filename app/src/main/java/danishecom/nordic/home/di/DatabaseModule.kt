package danishecom.nordic.home.di

import androidx.room.Room
import danishecom.nordic.home.data.database.DNHMEDatabase
import org.koin.dsl.module

private const val DB_NAME = "dnhme_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = DNHMEDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<DNHMEDatabase>().cartItemDao() }

    single { get<DNHMEDatabase>().orderDao() }
}