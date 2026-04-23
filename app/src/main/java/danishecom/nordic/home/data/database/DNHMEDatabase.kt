package danishecom.nordic.home.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import danishecom.nordic.home.data.dao.CartItemDao
import danishecom.nordic.home.data.dao.OrderDao
import danishecom.nordic.home.data.database.converter.Converters
import danishecom.nordic.home.data.entity.CartItemEntity
import danishecom.nordic.home.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class DNHMEDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}