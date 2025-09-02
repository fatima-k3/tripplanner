package ir.shariaty.travelplanner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ViewItems extends DialogFragment {
    private int luggageId;
    private List<MyLuggageItem> items;
    private luggageItemAdapter adapter;

    public ViewItems(int luggageId) {
        this.luggageId = luggageId;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.view_items_to_do_list, container, false);

        RecyclerView recyclerItems = view.findViewById(R.id.recyclerItems);
        if (recyclerItems == null) {
            Toast.makeText(getContext(), "خطا در بارگذاری لیست", Toast.LENGTH_SHORT).show();
            dismiss();
            return view;
        }
        recyclerItems.setLayoutManager(new LinearLayoutManager(getContext()));


        new Thread(() -> {
            items = MyApplication.database.luggageDAO().getItemsForLuggage(luggageId);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (items != null && !items.isEmpty()) {
                        adapter = new luggageItemAdapter(items);
                        recyclerItems.setAdapter(adapter);
                    } else {
                        Toast.makeText(getContext(), "هیچ آیتمی برای این چمدان یافت نشد", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();

        Button btnSave = view.findViewById(R.id.saveButton);
        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                if (items != null) {
                    new Thread(() -> {
                        for (MyLuggageItem item : items) {
                            MyApplication.database.luggageDAO().updateItemChecked(item.id, item.isPacked());
                        }
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                Toast.makeText(getContext(), "تغییرات ذخیره شد", Toast.LENGTH_SHORT).show();
                                dismiss();
                            });
                        }
                    }).start();
                } else {
                    Toast.makeText(getContext(), "هیچ آیتمی برای ذخیره وجود ندارد", Toast.LENGTH_SHORT).show();
                    dismiss();
                }
            });
        } else {
            Toast.makeText(getContext(), "دکمه ذخیره یافت نشد", Toast.LENGTH_SHORT).show();
        }

        return view;
    }
}