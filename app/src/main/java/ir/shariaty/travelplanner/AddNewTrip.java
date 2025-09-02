package ir.shariaty.travelplanner;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddNewTrip extends AppCompatActivity {
    Button saveButton, startDateButton, endDateButton, moveT;
    EditText uploadOrigin, uploadDestination, transportation, tripReson, placeToStayAddress;
    private DatePickerDialog startDatePickerDialog;
    private DatePickerDialog endDatePickerDialog;
    int hour, minute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_new_travel);

        // مقداردهی اولیه ویجت‌ها
        startDateButton = findViewById(R.id.startDatePicker);
        endDateButton = findViewById(R.id.endDatePicker);
        moveT = findViewById(R.id.moveTime);
        uploadOrigin = findViewById(R.id.uploadOrigin);
        uploadDestination = findViewById(R.id.uploadDestination);
        transportation = findViewById(R.id.transportation);
        tripReson = findViewById(R.id.tripReson);
        placeToStayAddress = findViewById(R.id.placeToStayAddress);
        saveButton = findViewById(R.id.saveTripButton);

        // تنظیم DatePickerDialog برای تاریخ شروع
        initStartDatePicker();
        startDateButton.setText(getTodaysDate());

        // تنظیم DatePickerDialog برای تاریخ پایان
        initEndDatePicker();
        endDateButton.setText(getTodaysDate());

        saveButton.setOnClickListener(view -> saveData());
    }

    private void initStartDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (datePicker, year, month, day) -> {
            month = month + 1;
            String date = makeDateString(day, month, year);
            startDateButton.setText(date); // فقط تاریخ شروع به‌روزرسانی می‌شود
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
            endDateButton.setText(date); // فقط تاریخ پایان به‌روزرسانی می‌شود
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
            moveT.setText(String.format(Locale.getDefault(), "%02d:%02d", hour, minute));
        };

        TimePickerDialog timePickerDialog = new TimePickerDialog(this, onTimeSetListener, hour, minute, true);
        timePickerDialog.setTitle("Select Time");
        timePickerDialog.show();
    }

    public void saveData() {

        String origin = uploadOrigin.getText().toString().trim();
        String destination = uploadDestination.getText().toString().trim();
        String startDate = startDateButton.getText().toString();
        String endDate = endDateButton.getText().toString();
        String moveTime = moveT.getText().toString().trim();
        String transportationn = transportation.getText().toString().trim();
        String tripReason = tripReson.getText().toString().trim();
        String placeAddress = placeToStayAddress.getText().toString().trim();

        if (origin.isEmpty() || destination.isEmpty()) {
            Toast.makeText(this, "لطفاً مبدا و مقصد را وارد کنید", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String[] startParts = startDate.split(" ");
            String[] endParts = endDate.split(" ");
            int startDay = Integer.parseInt(startParts[1]);
            int startMonth = getMonthNumber(startParts[0]);
            int startYear = Integer.parseInt(startParts[2]);
            int endDay = Integer.parseInt(endParts[1]);
            int endMonth = getMonthNumber(endParts[0]);
            int endYear = Integer.parseInt(endParts[2]);

            Calendar startCal = Calendar.getInstance();
            startCal.set(startYear, startMonth - 1, startDay);
            Calendar endCal = Calendar.getInstance();
            endCal.set(endYear, endMonth - 1, endDay);

            if (endCal.before(startCal)) {
                Toast.makeText(this, "تاریخ پایان نمی‌تواند قبل از تاریخ شروع باشد", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (Exception e) {
            Toast.makeText(this, "فرمت تاریخ نامعتبر است", Toast.LENGTH_SHORT).show();
            return;
        }

        DataClass dataClass = new DataClass(
                origin,
                destination,
                startDate,
                endDate,
                moveTime,
                transportationn,
                tripReason,
                placeAddress
        );

        // ذخیره در Firebase
        String currentDate = DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime());
        FirebaseDatabase.getInstance().getReference("Trips").child(currentDate)
                .setValue(dataClass)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(AddNewTrip.this, "سفر با موفقیت ذخیره شد", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(AddNewTrip.this, "خطا: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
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