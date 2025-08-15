package com.v2v.clock;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private VideoView clockVideo;
    private TextView alarmStatusText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize and start the video
        clockVideo = findViewById(R.id.clockVideo);
        String path = "android.resource://" + getPackageName() + "/" + R.raw.clock;
        Uri uri = Uri.parse(path);
        clockVideo.setVideoURI(uri);
        clockVideo.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            clockVideo.start();
        });

        // FAB to pick time
        findViewById(R.id.fab).setOnClickListener(view -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (TimePicker view1, int selectedHour, int selectedMinute) -> {
                        calendar.set(Calendar.HOUR_OF_DAY, selectedHour);
                        calendar.set(Calendar.MINUTE, selectedMinute);
                        calendar.set(Calendar.SECOND, 0);

                        setAlarm(calendar);
                    },
                    hour, minute, false
            );
            timePickerDialog.show();
        });

        findViewById(R.id.icon_world_clock).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, WorldClockActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.icon_stopwatch).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, StopWatchActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.timer).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, TimerActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        alarmStatusText = findViewById(R.id.noAlarmsText);

    }


    @SuppressLint("ScheduleExactAlarm")
    private void setAlarm(Calendar calendar) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        Intent intent = new Intent(this, AlarmReceiver.class);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE
        );

        alarmManager.setExact(
                AlarmManager.RTC_WAKEUP,
                calendar.getTimeInMillis(),
                pendingIntent
        );

        String timeText = String.format("Alarm set for %02d:%02d",
                calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE));

        alarmStatusText.setText(timeText); // 🔥 Update text on screen

        Toast.makeText(this, timeText, Toast.LENGTH_LONG).show();
    }

}
