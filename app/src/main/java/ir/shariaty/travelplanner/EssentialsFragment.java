package ir.shariaty.travelplanner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class EssentialsFragment extends Fragment implements LuggageAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private LuggageAdapter adapter;
    private List<MyLuggage> luggageList;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_essentials, container, false);

        recyclerView = view.findViewById(R.id.luggageRecycleView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        luggageList = new ArrayList<>();
        new Thread(() -> {
            // چک کردن null بودن getActivity
            if (getActivity() != null) {
                List<MyLuggage> data = MyApplication.database != null ?
                        MyApplication.database.luggageDAO().getAllLuggage() : new ArrayList<>();
                getActivity().runOnUiThread(() -> {
                    luggageList.addAll(data);
                    adapter = new LuggageAdapter(luggageList, EssentialsFragment.this);
                    recyclerView.setAdapter(adapter);
                });
            }
        }).start();

        FloatingActionButton fab = view.findViewById(R.id.addLuggageButton);
        fab.setOnClickListener(v -> {
            AddLuggageDialog dialog = new AddLuggageDialog();
            dialog.show(getParentFragmentManager(), "add_luggage_dialog");
        });

        return view;
    }


    public void onItemClick(MyLuggage luggage) {
        ViewItems dialog = new ViewItems(luggage.id);
        dialog.show(getParentFragmentManager(), "view_items_to_do_list");
    }
}