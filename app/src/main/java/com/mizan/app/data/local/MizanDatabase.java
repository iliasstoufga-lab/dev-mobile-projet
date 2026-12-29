package com.mizan.app.data.local;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Product.class}, version = 1, exportSchema = false)
public abstract class MizanDatabase extends RoomDatabase {
    private static volatile MizanDatabase INSTANCE;
    public abstract ProductDao productDao();
    public static MizanDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (MizanDatabase.class) {
                if (INSTANCE == null) INSTANCE = Room.databaseBuilder(context.getApplicationContext(), MizanDatabase.class, "mizan.db").build();
            }
        }
        return INSTANCE;
    }
}
