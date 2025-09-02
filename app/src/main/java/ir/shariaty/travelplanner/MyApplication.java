package ir.shariaty.travelplanner;

import android.app.Application;
import androidx.room.Room;

public class MyApplication extends Application {
    public static AppDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        database = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "travel db")
                .build();
    }
}