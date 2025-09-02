package ir.shariaty.travelplanner;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "luggage_items",
        foreignKeys = @ForeignKey(entity = MyLuggage.class,
                parentColumns = "id",
                childColumns = "luggageId",
                onDelete = ForeignKey.CASCADE))
public class MyLuggageItem {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public boolean isPacked;
    public int luggageId;


    public MyLuggageItem(int luggageId, String name) {
        this.luggageId = luggageId;
        this.isPacked = false;
        this.name = name;
    }

    public MyLuggageItem() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLuggageId() {
        return luggageId;
    }

    public void setLuggageId(int luggageId) {
        this.luggageId = luggageId;
    }

    public boolean isPacked() {
        return isPacked;
    }

    public void setPacked(boolean packed) {
        isPacked = packed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
