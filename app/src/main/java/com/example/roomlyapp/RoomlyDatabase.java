package com.example.roomlyapp;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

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
                    ).fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }
}
