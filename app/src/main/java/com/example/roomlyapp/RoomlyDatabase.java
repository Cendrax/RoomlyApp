package com.example.roomlyapp;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.Executors;

@Database(entities = {User.class, Profile.class, Listing.class, Chat.class}, version = 1)
public abstract class RoomlyDatabase extends RoomDatabase{

    private static volatile RoomlyDatabase INSTANCE;

    public abstract UserDAO userDAO();
    public abstract ProfileDAO profileDAO();
    public abstract ListingDAO listingDAO();
    public abstract ChatDAO chatDAO();

    public static RoomlyDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (RoomlyDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            RoomlyDatabase.class,
                            "roomly_database"
                    ).addCallback(new RoomDatabase.Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            Executors.newSingleThreadExecutor().execute(() -> {
                                User admin = new User("admin", "Admin", "Account", 99, "admin@email.com", "admin", "");
                                getInstance(context).userDAO().insertUser(admin);
                            });
                        }
                    }).fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }
}
