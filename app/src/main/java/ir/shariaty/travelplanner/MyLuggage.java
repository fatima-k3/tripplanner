package ir.shariaty.travelplanner;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "luggage")
public class MyLuggage {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String title;

    public MyLuggage(String title) {
        this.title = title;
    }

    public MyLuggage(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
