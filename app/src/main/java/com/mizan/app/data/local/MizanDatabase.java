package com.mizan.app.data.local;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {Product.class, Sale.class}, version = 2, exportSchema = false)
public abstract class MizanDatabase extends RoomDatabase {
    private static volatile MizanDatabase INSTANCE;
    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE IF NOT EXISTS sales (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, productId INTEGER NOT NULL, productName TEXT, quantity INTEGER NOT NULL, unitPrice REAL NOT NULL, total REAL NOT NULL, soldAt INTEGER NOT NULL)");
        }
    };
    public abstract ProductDao productDao();
    public abstract SaleDao saleDao();
    public static MizanDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (MizanDatabase.class) {
                if (INSTANCE == null) INSTANCE = Room.databaseBuilder(context.getApplicationContext(), MizanDatabase.class, "mizan.db")
                    .addMigrations(MIGRATION_1_2).build();
            }
        }
        return INSTANCE;
    }
}
