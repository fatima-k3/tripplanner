package ir.shariaty.travelplanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ViewHolder> {
    private List<MyLuggageItem> items;

    public ItemAdapter(List<MyLuggageItem> items) {
        this.items = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.to_do_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        MyLuggageItem item = items.get(position);
        holder.editItemName.setText(item.getName());
        holder.checkBox.setChecked(item.isPacked());
        holder.checkBox.setOnCheckedChangeListener((buttonView, isPacked) -> item.isPacked = isPacked);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        EditText editItemName;
        CheckBox checkBox;
        public ViewHolder(View itemView) {
            super(itemView);
            editItemName = itemView.findViewById(R.id.edit_item_name);
            checkBox = itemView.findViewById(R.id.checkbox_item);
        }
    }
}
