package ir.shariaty.travelplanner;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface LuggageDAO {
    @Insert
    long insertLuggage(MyLuggage luggage);

    @Insert
    void insertItems(List<MyLuggageItem> items);

    @Query("SELECT * FROM luggage")
    List<MyLuggage> getAllLuggage();

    @Query("SELECT * FROM luggage_items WHERE luggageId = :luggageId")
    List<MyLuggageItem> getItemsForLuggage(int luggageId);

    @Query("UPDATE luggage_items SET isPacked = :isPacked WHERE id = :id")
    void updateItemChecked(int id, boolean isPacked);
}