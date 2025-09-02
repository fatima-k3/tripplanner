package ir.shariaty.travelplanner;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LuggageDetailActivity extends AppCompatActivity {
    private int luggageId;
    private List<MyLuggageItem> itemList = new ArrayList<>();
    private ItemAdapter adapter;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_luggage_item);

        luggageId = getIntent().getIntExtra("luggageId", -1);
        if (luggageId == -1) {
            Toast.makeText(this, "شناسه چمدان نامعتبر است", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        db = MyApplication.database;
        if (db == null) {
            Toast.makeText(this, "خطا در اتصال به دیتابیس", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        RecyclerView recyclerView = findViewById(R.id.itemRecyclerView);
        if (recyclerView == null) {
            Toast.makeText(this, "خطا در بارگذاری لیست", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ItemAdapter(itemList);
        recyclerView.setAdapter(adapter);

        EditText etNewItem = findViewById(R.id.luggageItem);
        Button btnAdd = findViewById(R.id.addItemButton);

        if (etNewItem == null || btnAdd == null) {
            Toast.makeText(this, "خطا در بارگذاری رابط کاربری", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        btnAdd.setOnClickListener(v -> {
            String newItemName = etNewItem.getText().toString().trim();
            if (!newItemName.isEmpty()) {
                addNewItem(newItemName);
                etNewItem.setText("");
            } else {
                Toast.makeText(this, "لطفاً نام آیتم را وارد کنید", Toast.LENGTH_SHORT).show();
            }
        });

        loadItems();
    }

    private void addNewItem(String itemName) {
        new Thread(() -> {
            MyLuggageItem newItem = new MyLuggageItem(luggageId, itemName);
            db.luggageDAO().insertItems((List<MyLuggageItem>) newItem); // فرض بر وجود متد insertItem
            runOnUiThread(() -> loadItems());
        }).start();
    }

    private void loadItems() {
        new Thread(() -> {
            List<MyLuggageItem> newList = db.luggageDAO().getItemsForLuggage(luggageId);
            runOnUiThread(() -> {
                itemList.clear();
                if (newList != null) {
                    itemList.addAll(newList);
                }
                adapter.notifyDataSetChanged();
            });
        }).start();
    }
}