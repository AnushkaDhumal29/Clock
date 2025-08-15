package com.v2v.clock;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class WorldClockActivity extends AppCompatActivity {

    private LinearLayout worldClockContainer;
    private Handler handler = new Handler();

    private final String[] cities = {"New York", "London", "Tokyo", "Mumbai"};
    private final String[] timeZones = {"America/New_York", "Europe/London", "Asia/Tokyo", "Asia/Kolkata"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.worldclock_activity);

        worldClockContainer = findViewById(R.id.worldClockContainer);

        for (int i = 0; i < cities.length; i++) {
            View clockView = LayoutInflater.from(this).inflate(R.layout.item_world_clock, worldClockContainer, false);
            TextView cityText = clockView.findViewById(R.id.cityName);
            cityText.setText(cities[i]);
            worldClockContainer.addView(clockView);
        }

        findViewById(R.id.icon_alarm).setOnClickListener(v -> {
            startActivity(new Intent(WorldClockActivity.this, WorldClockActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });



        findViewById(R.id.icon_stopwatch).setOnClickListener(v -> {
            startActivity(new Intent(WorldClockActivity.this, StopWatchActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.timer).setOnClickListener(v -> {
            startActivity(new Intent(WorldClockActivity.this, TimerActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });
        updateClocks.run();


    }

    private final Runnable updateClocks = new Runnable() {
        @Override
        public void run() {
            for (int i = 0; i < timeZones.length; i++) {
                View view = worldClockContainer.getChildAt(i);
                TextView timeText = view.findViewById(R.id.cityTime);
                SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a", Locale.getDefault());
                sdf.setTimeZone(TimeZone.getTimeZone(timeZones[i]));
                timeText.setText(sdf.format(new Date()));
            }
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateClocks);
    }
}
