package ir.shariaty.travelplanner;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TimePicker;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;


import com.google.firebase.database.DatabaseReference;

import java.util.Calendar;
import java.util.Locale;

public class UpdateActivity extends AppCompatActivity{
    Button updateStartDate,updateEndDate,updateMoveTime,updateButton;
    EditText updateOrigin, updateDestination,updateTransportation,updateTripReason,updatePlaceToStayAddress;
    String origin, destination, startDate, endDate, moveTime, transportation, placeToStayAddress, tripReason;
    String key;
    DatabaseReference databaseReference;
    private DatePickerDialog startDatePickerDialog;
    private DatePickerDialog endDatePickerDialog;
    int hour, minute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.update_activity);

        updateButton = findViewById(R.id.updateButton);
        updateOrigin = findViewById(R.id.updateOrigin);
        updateDestination = findViewById(R.id.updateDestination);
        updateStartDate = findViewById(R.id.updateStartDatePicker);
        updateEndDate = findViewById(R.id.updateEndDatePicker);
        updateMoveTime = findViewById(R.id.updateMoveTime);
        updateTransportation = findViewById(R.id.updateTransportation);
        updatePlaceToStayAddress = findViewById(R.id.updatePlaceToStayAddress);
        updateTripReason = findViewById(R.id.updateTripReason);


        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            updateOrigin.setText(bundle.getString("origin"));
            updateDestination.setText(bundle.getString("destination"));
            updateStartDate.setText(bundle.getString("startDate"));
            updateEndDate.setText(bundle.getString("endDate"));
            updateMoveTime.setText(bundle.getString("moveTime"));
            updateTransportation.setText(bundle.getString("transportation"));
            updatePlaceToStayAddress.setText(bundle.getString("placeToStayAddress"));
            updateTripReason.setText(bundle.getString("tripReason"));
            key = bundle.getString("Key");
        }

        databaseReference = FirebaseDatabase.getInstance().getReference("Trips").child(key);

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
                Intent intent = new Intent(UpdateActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
    public void saveData() {
        AlertDialog.Builder builder = new AlertDialog.Builder(UpdateActivity.this);
        builder.setCancelable(false);
        builder.setView(R.layout.progress_layout);
        AlertDialog dialog = builder.create();
        dialog.show();

        updateData(dialog);
    }

    public void updateData(AlertDialog dialog) {

        String origin = updateOrigin.getText().toString().trim();
        String destination = updateDestination.getText().toString().trim();
        String startDate = updateStartDate.getText().toString().trim();
        String endDate = updateEndDate.getText().toString().trim();
        String moveTime = updateMoveTime.getText().toString().trim();
        String transportation = updateTransportation.getText().toString().trim();
        String placeToStayAddress = updatePlaceToStayAddress.getText().toString().trim();
        String tripReason = updateTripReason.getText().toString().trim();


        DataClass dataClass = new DataClass(origin, destination, startDate, endDate, moveTime, transportation, placeToStayAddress, tripReason);


        databaseReference.setValue(dataClass).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {

                    Toast.makeText(UpdateActivity.this, "اطلاعات ویرایش شدند", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    finish();
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {

                Toast.makeText(UpdateActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });
    }
    private void initStartDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (datePicker, year, month, day) -> {
            month = month + 1;
            String date = makeDateString(day, month, year);
            updateStartDate.setText(date);
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_LIGHT;
        startDatePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);
    }

    private void initEndDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (datePicker, year, month, day) -> {
            month = month + 1;
            String date = makeDateString(day, month, year);
            updateEndDate.setText(date);
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_LIGHT;
        endDatePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);
    }

    private String getTodaysDate() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;
        int day = cal.get(Calendar.DAY_OF_MONTH);
        return makeDateString(day, month, year);
    }

    private String makeDateString(int day, int month, int year) {
        return getMonthFormat(month) + " " + day + " " + year;
    }

    private String getMonthFormat(int month) {
        switch (month) {
            case 1: return "JAN";
            case 2: return "FEB";
            case 3: return "MAR";
            case 4: return "APR";
            case 5: return "MAY";
            case 6: return "JUN";
            case 7: return "JUL";
            case 8: return "AUG";
            case 9: return "SEP";
            case 10: return "OCT";
            case 11: return "NOV";
            case 12: return "DEC";
            default: return "JAN";
        }
    }

    public void openDatePicker(View view) {
        if (view.getId() == R.id.startDatePicker) {
            startDatePickerDialog.show();
        } else if (view.getId() == R.id.endDatePicker) {
            endDatePickerDialog.show();
        }
    }

    public void popTimePicker(View view) {
        TimePickerDialog.OnTimeSetListener onTimeSetListener = (timePicker, selectedHour, selectedMinute) -> {
            hour = selectedHour;
            minute = selectedMinute;
            updateMoveTime.setText(String.format(Locale.getDefault(), "%02d:%02d", hour, minute));
        };

        TimePickerDialog timePickerDialog = new TimePickerDialog(this, onTimeSetListener, hour, minute, true);
        timePickerDialog.setTitle("Select Time");
        timePickerDialog.show();
    }
    private int getMonthNumber(String month) {
        switch (month.toUpperCase()) {
            case "JAN": return 1;
            case "FEB": return 2;
            case "MAR": return 3;
            case "APR": return 4;
            case "MAY": return 5;
            case "JUN": return 6;
            case "JUL": return 7;
            case "AUG": return 8;
            case "SEP": return 9;
            case "OCT": return 10;
            case "NOV": return 11;
            case "DEC": return 12;
            default: return 1;
        }
    }

}
