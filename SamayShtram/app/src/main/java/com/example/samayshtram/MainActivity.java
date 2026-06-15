package com.example.samayshtram;
import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Calendar;
public class MainActivity extends AppCompatActivity {

    private EditText e1, e2, e3, e4;

    private Button btn1;
    private int alarmId = 0;

    // Firebase Database Reference
    //private DatabaseReference mDatabase;
    DatabaseReference firebaseDatabase;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔧 Initialize Firebase
        //firebaseDatabase = FirebaseDatabase.getInstance();

        e1 = findViewById(R.id.ed1);
        e2 = findViewById(R.id.ed2);
        e3 = findViewById(R.id.ed3);
        e4 = findViewById(R.id.ed4);
        btn1 = findViewById(R.id.btn1);

        e3.setOnClickListener(v -> openDatePicker());
        e4.setOnClickListener(v -> openTimePicker());

        firebaseDatabase=FirebaseDatabase.getInstance().getReference().child("Details");
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                insertDetails();
            }
        });

    }
    private void insertDetails()
    {
        String alarmId = firebaseDatabase.push().getKey();

        String name = e1.getText().toString().trim();
        String activity = e2.getText().toString().trim();
        String date = e3.getText().toString().trim();
        String time = e4.getText().toString().trim();

        if (name.isEmpty() || activity.isEmpty() || date.isEmpty() || time.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
            //Log.e("FIREBASE", "Missing fields");
            return;
        }

        Details details = new Details(name, activity, date, time);
        Log.d("FIREBASE", "Details object created: " + details.getName());


        firebaseDatabase.push().setValue(details)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(MainActivity.this, "Activity set successfully!", Toast.LENGTH_SHORT).show();
                    setAlarm(name, activity, date, time, alarmId);
                    Log.d("FIREBASE", "Data written to Firebase successfully.");
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(MainActivity.this, "Failed to write to Firebase: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    Log.e("FIREBASE", "Failed to write", e);
                });
    }



    private void setAlarm(String name, String activity, String date, String time, String alarmId) {
        try {
            String[] dateParts = date.split("/");
            String[] timeParts = time.split(":");

            Calendar alarmCalendar = Calendar.getInstance();
            alarmCalendar.set(
                    Integer.parseInt(dateParts[0]),
                    Integer.parseInt(dateParts[1]) - 1,
                    Integer.parseInt(dateParts[2]),
                    Integer.parseInt(timeParts[0]),
                    Integer.parseInt(timeParts[1]),
                    0);

            if (alarmCalendar.getTimeInMillis() <= System.currentTimeMillis()) {
                Toast.makeText(MainActivity.this,"Please select a future time",Toast.LENGTH_SHORT).show();
                //showToast("Please select a future time");
                return;
            }

            Intent alarmIntent = new Intent(this, AlarmReceiver.class);
            alarmIntent.putExtra("name", name);
            alarmIntent.putExtra("activity", activity);
            alarmIntent.putExtra("date", date);
            alarmIntent.putExtra("time", time);
            alarmIntent.putExtra("alarmId", this.alarmId++);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    this.alarmId,
                    alarmIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        alarmCalendar.getTimeInMillis(),
                        pendingIntent);
            } else {
                alarmManager.setExact(
                        AlarmManager.RTC_WAKEUP,
                        alarmCalendar.getTimeInMillis(),
                        pendingIntent);
            }
            // Toast.makeText(MainActivity.this,"Alarm set successfully!",Toast.LENGTH_SHORT).show();

            //showToast("Alarm set successfully!");

            // Start SecondActivity
            Intent intent = new Intent(getApplicationContext(), SecondActivity.class);
            intent.putExtra("msg1", name);
            intent.putExtra("msg2", activity);
            intent.putExtra("msg3", time);
            intent.putExtra("msg4", date);
            startActivity(intent);


        } catch (Exception e)
        {
            Toast.makeText(MainActivity.this,"Error setting alarm: " + e.getMessage(),Toast.LENGTH_SHORT).show();

            // showToast("Error setting alarm: " + e.getMessage());
            Log.e("Alarm", "Error setting alarm", e);
        }
    }

    private void openDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,
                (view, year1, month1, dayOfMonth) -> e3.setText(year1 + "/" + (month1 + 1) + "/" + dayOfMonth),
                year, month, day);
        datePickerDialog.show();
    }

    private void openTimePicker() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this,
                (view, hourOfDay, minute1) -> e4.setText(hourOfDay + ":" + String.format("%02d", minute1)),
                hour, minute, true);
        timePickerDialog.show();
    }
}

