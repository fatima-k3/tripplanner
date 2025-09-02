package ir.shariaty.travelplanner;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DetailActivity extends AppCompatActivity {


    TextView origin, destination,tripStartDate,tripEndDate,moveTime
    ,transportation,tripReason,placeToStayAddress;
    FloatingActionButton deleteButton, editButton;
    String key = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tripStartDate = findViewById(R.id.startDatePicker);
        tripEndDate = findViewById(R.id.endDatePicker);
        moveTime = findViewById(R.id.moveTime);
        origin = findViewById(R.id.uploadOrigin);
        destination = findViewById(R.id.uploadDestination);
        transportation = findViewById(R.id.transportation);
        tripReason = findViewById(R.id.tripReson);
        placeToStayAddress = findViewById(R.id.placeToStayAddress);
        deleteButton = findViewById(R.id.deleteButton);
        editButton = findViewById(R.id.editButton);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null){
            tripStartDate.setText(bundle.getString("startDate"));
            tripEndDate.setText(bundle.getString("endDate"));
            moveTime.setText(bundle.getString("moveTime"));
            origin.setText(bundle.getString("origin"));
            destination.setText(bundle.getString("destination"));
            transportation.setText(bundle.getString("transportation"));
            tripReason.setText(bundle.getString("tripReason"));
            placeToStayAddress.setText(bundle.getString("placeToStayAddress"));
            key = bundle.getString("Key");
        }
        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Trips");

                // Only remove from Firebase Realtime Database
                reference.child(key).removeValue()
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                Toast.makeText(DetailActivity.this, "حذف شد", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(getApplicationContext(), MainActivity.class));
                                finish();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(DetailActivity.this, "حذف نشد", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });


        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    if (editButton == null) {
                        Toast.makeText(DetailActivity.this, "دکمه ویرایش یافت نشد", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (key == null || key.isEmpty() || tripStartDate == null || tripEndDate == null ||
                            moveTime == null || origin == null || destination == null ||
                            transportation == null || tripReason == null || placeToStayAddress == null) {
                        Toast.makeText(DetailActivity.this, "اطلاعات سفر کامل نیست", Toast.LENGTH_SHORT).show();
                        return;
                    }
                Intent intent = new Intent(DetailActivity.this, UpdateActivity.class)
                        .putExtra("startDate", tripStartDate.getText().toString())
                        .putExtra("endDate", tripEndDate.getText().toString())
                        .putExtra("moveTime", moveTime.getText().toString())
                        .putExtra("origin", origin.getText().toString())
                        .putExtra("destination", destination.getText().toString())
                        .putExtra("transportation", transportation.getText().toString())
                        .putExtra("tripReason", tripReason.getText().toString())
                        .putExtra("placeToStayAddress", placeToStayAddress.getText().toString())
                        .putExtra("Key", key);
                startActivity(intent);
            }
        });
    }
}
