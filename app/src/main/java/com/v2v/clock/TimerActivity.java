package com.v2v.clock;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class TimerActivity extends AppCompatActivity {

    private TextView timerDisplay;
    private Button startPauseBtn, resetBtn, setTimeBtn;

    private CountDownTimer countDownTimer;
    private boolean isRunning = false;
    private long totalMillis = 0;
    private long timeLeftMillis = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.timer_activity);

        timerDisplay = findViewById(R.id.timerDisplay);
        startPauseBtn = findViewById(R.id.startPauseBtn);
        resetBtn = findViewById(R.id.resetBtn);
        setTimeBtn = findViewById(R.id.setTimeBtn);

        setTimeBtn.setOnClickListener(v -> {
            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    this,
                    (view, hourOfDay, minute) -> {
                        totalMillis = (hourOfDay * 60L + minute) * 60 * 1000;
                        timeLeftMillis = totalMillis;
                        updateDisplay();
                    },
                    0, 0, true
            );
            timePickerDialog.show();
        });

        startPauseBtn.setOnClickListener(v -> {
            if (!isRunning) {
                if (timeLeftMillis > 0) {
                    startTimer();
                } else {
                    Toast.makeText(this, "Please set time first", Toast.LENGTH_SHORT).show();
                }
            } else {
                pauseTimer();
            }
        });


        findViewById(R.id.icon_alarm).setOnClickListener(v -> {
            startActivity(new Intent(TimerActivity.this, WorldClockActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.icon_world_clock).setOnClickListener(v -> {
            startActivity(new Intent(TimerActivity.this, WorldClockActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.icon_stopwatch).setOnClickListener(v -> {
            startActivity(new Intent(TimerActivity.this, StopWatchActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });


        resetBtn.setOnClickListener(v -> resetTimer());
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftMillis, 1000) {
            public void onTick(long millisUntilFinished) {
                timeLeftMillis = millisUntilFinished;
                updateDisplay();
            }

            public void onFinish() {
                isRunning = false;
                startPauseBtn.setText("Start");
                timerDisplay.setText("00:00");
                Toast.makeText(TimerActivity.this, "Timer Finished!", Toast.LENGTH_SHORT).show();
            }
        }.start();

        isRunning = true;
        startPauseBtn.setText("Pause");
    }

    private void pauseTimer() {
        countDownTimer.cancel();
        isRunning = false;
        startPauseBtn.setText("Start");
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timeLeftMillis = totalMillis;
        isRunning = false;
        startPauseBtn.setText("Start");
        updateDisplay();
    }

    private void updateDisplay() {
        int minutes = (int) (timeLeftMillis / 1000) / 60;
        int seconds = (int) (timeLeftMillis / 1000) % 60;
        timerDisplay.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds));
    }
}
