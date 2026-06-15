package com.example.samayshtram;
import android.app.Activity;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class AlarmNotificationActivity extends Activity {

    private Ringtone ringtone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm_notification);

        // Initialize views
        TextView nameTextView = findViewById(R.id.nameTextView);
        TextView activityTextView = findViewById(R.id.activityTextView);
        TextView timeTextView = findViewById(R.id.timeTextView);
        TextView dateTextView = findViewById(R.id.dateTextView);
        Button dismissButton = findViewById(R.id.dismissButton);

        // Set alarm data
        nameTextView.setText(getIntent().getStringExtra("name"));
        activityTextView.setText(getIntent().getStringExtra("activity"));
        timeTextView.setText(getIntent().getStringExtra("time"));
        dateTextView.setText(getIntent().getStringExtra("date"));

        // Play alarm sound
        playAlarmSound();

        // Dismiss button click handler
        dismissButton.setOnClickListener(v -> dismissAlarm());
    }

    private void playAlarmSound() {
        try {
            Uri alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM);
            if (alarmSound == null) {
                alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
            }
            ringtone = RingtoneManager.getRingtone(this, alarmSound);
            ringtone.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void dismissAlarm() {
        if (ringtone != null && ringtone.isPlaying()) {
            ringtone.stop();
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ringtone != null && ringtone.isPlaying()) {
            ringtone.stop();
        }
    }

}