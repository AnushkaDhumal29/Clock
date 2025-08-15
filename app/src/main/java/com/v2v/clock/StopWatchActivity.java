package com.v2v.clock;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StopWatchActivity extends AppCompatActivity {

    private TextView stopwatchTime;
    private Button startPauseBtn, resetBtn;

    private Handler handler = new Handler();
    private boolean isRunning = false;
    private long startTime = 0L;
    private long timeBuffer = 0L;

    private final Runnable updateTimer = new Runnable() {
        public void run() {
            long timeElapsed = System.currentTimeMillis() - startTime + timeBuffer;

            int millis = (int) (timeElapsed % 1000) / 10;
            int seconds = (int) (timeElapsed / 1000) % 60;
            int minutes = (int) ((timeElapsed / (1000 * 60)) % 60);
            int hours = (int) (timeElapsed / (1000 * 60 * 60));

            String formattedTime = String.format("%02d:%02d:%02d.%02d", hours, minutes, seconds, millis);
            stopwatchTime.setText(formattedTime);

            if (isRunning) {
                handler.postDelayed(this, 10);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.stopwatch_activity);

        stopwatchTime = findViewById(R.id.stopwatchTime);
        startPauseBtn = findViewById(R.id.startPauseBtn);
        resetBtn = findViewById(R.id.resetBtn);

        startPauseBtn.setOnClickListener(v -> {
            if (!isRunning) {
                startTime = System.currentTimeMillis();
                handler.post(updateTimer);
                startPauseBtn.setText("Pause");
                isRunning = true;
            } else {
                timeBuffer += System.currentTimeMillis() - startTime;
                handler.removeCallbacks(updateTimer);
                startPauseBtn.setText("Start");
                isRunning = false;
            }
        });

        resetBtn.setOnClickListener(v -> {
            handler.removeCallbacks(updateTimer);
            isRunning = false;
            startTime = 0L;
            timeBuffer = 0L;
            stopwatchTime.setText("00:00:00.00");
            startPauseBtn.setText("Start");
        });

        findViewById(R.id.icon_alarm).setOnClickListener(v -> {
            startActivity(new Intent(StopWatchActivity.this, WorldClockActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });


        findViewById(R.id.icon_world_clock).setOnClickListener(v -> {
            startActivity(new Intent(StopWatchActivity.this, WorldClockActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.timer).setOnClickListener(v -> {
            startActivity(new Intent(StopWatchActivity.this, TimerActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isRunning) {
            timeBuffer += System.currentTimeMillis() - startTime;
            handler.removeCallbacks(updateTimer);
            isRunning = false;
            startPauseBtn.setText("Start");
        }
    }
}
