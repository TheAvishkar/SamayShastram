package com.example.samayshtram;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class AlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Get alarm data
        String name = intent.getStringExtra("name");
        String activity = intent.getStringExtra("activity");
        String date = intent.getStringExtra("date");
        String time = intent.getStringExtra("time");
        int alarmId = intent.getIntExtra("alarmId", 0);

        // Play alarm sound
        //playAlarmSound(context);

        // Vibrate
        vibrateDevice(context);

        // Show notification (with fallback icon)
        showNotification(context, name, activity, date, time, alarmId);

        // Launch full-screen activity
        launchAlarmActivity(context, name, activity, date, time);
    }


    private void vibrateDevice(Context context) {
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null && vibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE));
            } else {
                vibrator.vibrate(1000);
            }
        }
    }

    private void showNotification(Context context, String name, String activity, String date, String time, int alarmId) {
        // Use default app icon if ic_alarm doesn't exist
        int iconResId = context.getResources().getIdentifier("ic_alarm", "drawable", context.getPackageName());
        if (iconResId == 0) {
            iconResId = android.R.drawable.ic_dialog_alert; // Fallback icon
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "alarm_channel")
                .setSmallIcon(iconResId)
                .setContentTitle("SamayShtram: " + name)
                .setContentText(activity + " at " + time + " on " + date)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notificationManager.notify(alarmId, builder.build());
    }

    private void launchAlarmActivity(Context context, String name, String activity, String date, String time) {
        Intent fullScreenIntent = new Intent(context, AlarmNotificationActivity.class);
        fullScreenIntent.putExtra("name", name);
        fullScreenIntent.putExtra("activity", activity);
        fullScreenIntent.putExtra("date", date);
        fullScreenIntent.putExtra("time", time);
        fullScreenIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(fullScreenIntent);
    }
}