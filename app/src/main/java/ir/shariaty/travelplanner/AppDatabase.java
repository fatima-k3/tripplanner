package ir.shariaty.travelplanner;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {MyLuggage.class, MyLuggageItem.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract LuggageDAO luggageDAO();
}