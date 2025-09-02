package ir.shariaty.travelplanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LuggageAdapter extends RecyclerView.Adapter<LuggageAdapter.ViewHolder> {

    private final List<MyLuggage> luggageList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(MyLuggage luggage);
    }

    public LuggageAdapter(List<MyLuggage> luggageList, OnItemClickListener listener) {
        this.luggageList = luggageList;
        this.listener = listener;
    }

    @NonNull



    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.luggage_racycle_view, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MyLuggage luggage = luggageList.get(position);

        holder.textLuggageName.setText(luggage.title != null ? luggage.title : "بدون نام");
        holder.itemView.setOnClickListener(v -> listener.onItemClick(luggage));
    }

    @Override
    public int getItemCount() {
        return luggageList != null ? luggageList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView textLuggageName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textLuggageName = itemView.findViewById(R.id.luggageName);
        }
    }
}