package ir.shariaty.travelplanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class luggageItemAdapter extends RecyclerView.Adapter<luggageItemAdapter.ViewHolder> {
    private List<MyLuggageItem> items;

    public luggageItemAdapter(List<MyLuggageItem> items) {
        this.items = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.luggage_item_recycle_view, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        MyLuggageItem item = items.get(position);
        holder.itemName.setText(item.getName());
        holder.checkBox.setChecked(item.isPacked());
        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setPacked(isChecked);
        });
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView itemName;
        CheckBox checkBox;

        public ViewHolder(View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.edit_item_name); // ID باید در XML باشد
            checkBox = itemView.findViewById(R.id.checkbox_item);
        }
    }
}