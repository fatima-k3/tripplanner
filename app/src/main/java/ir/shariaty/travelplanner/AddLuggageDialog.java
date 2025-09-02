package ir.shariaty.travelplanner;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AddLuggageDialog extends DialogFragment {
    private final List<MyLuggageItem> items = new ArrayList<>();
    private ItemAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.add_luggage_dialog, container, false);

        EditText editTripName = view.findViewById(R.id.edit_trip_name);
        RecyclerView recyclerItems = view.findViewById(R.id.recycler_items);
        if (recyclerItems == null || editTripName == null) {
            Toast.makeText(getContext(), "خطا در بارگذاری رابط کاربری", Toast.LENGTH_SHORT).show();
            dismiss();
            return view;
        }
        recyclerItems.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ItemAdapter(items);
        recyclerItems.setAdapter(adapter);

        Button btnAddItem = view.findViewById(R.id.addLuggageButton);
        if (btnAddItem != null) {
            btnAddItem.setOnClickListener(v -> {
                MyLuggageItem newItem = new MyLuggageItem();
                newItem.setName(""); // کاربر بعداً ویرایش می‌کند
                newItem.setPacked(false);
                items.add(newItem);
                adapter.notifyItemInserted(items.size() - 1);
                recyclerItems.scrollToPosition(items.size() - 1);
            });
        }

        Button btnSave = view.findViewById(R.id.saveButton);
        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                String tripName = editTripName.getText().toString().trim();
                if (tripName.isEmpty()) {
                    Toast.makeText(getContext(), "لطفاً نام سفر را وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (items.isEmpty()) {
                    Toast.makeText(getContext(), "لطفاً حداقل یک آیتم اضافه کنید", Toast.LENGTH_SHORT).show();
                    return;
                }



                new Thread(() -> {
                    try {
                        MyLuggage luggage = new MyLuggage();
                        luggage.title = tripName;
                        long insertedLuggageId = MyApplication.database.luggageDAO().insertLuggage(luggage);
                        if (insertedLuggageId == -1) {
                            if (getActivity() != null) {
                                getActivity().runOnUiThread(() -> {
                                    Toast.makeText(getContext(), "خطا در ذخیره چمدان", Toast.LENGTH_SHORT).show();
                                });
                            }
                            return;
                        }
                        for (MyLuggageItem item : items) {
                            item.luggageId = (int) insertedLuggageId;
                        }
                        MyApplication.database.luggageDAO().insertItems(items);

                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                Toast.makeText(getContext(), "چمدان و آیتم‌ها ذخیره شدند", Toast.LENGTH_SHORT).show();
                                dismiss();
                            });
                        }
                    } catch (Exception e) {
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                Toast.makeText(getContext(), "خطا: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                            });
                        }
                    }
                }).start();


            });
        }

        return view;
    }
}