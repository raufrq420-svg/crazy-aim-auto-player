package com.crazyaim.autoplayer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(40, 40, 40, 40);
        layout.setBackgroundColor(Color.parseColor("#101827"));

        TextView title = new TextView(this);
        title.setText("CRAZY AIM\nAUTO PLAYER");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Status: Stopped");
        status.setTextSize(18);
        status.setTextColor(Color.WHITE);
        status.setPadding(0, 40, 0, 40);

        Button start = new Button(this);
        start.setText("START AUTO PLAY");
        start.setBackgroundColor(Color.parseColor("#16A34A"));
        start.setTextColor(Color.WHITE);

        Button stop = new Button(this);
        stop.setText("STOP AUTO PLAY");
        stop.setBackgroundColor(Color.parseColor("#DC2626"));
        stop.setTextColor(Color.WHITE);

        start.setOnClickListener(v ->
            status.setText("Automation not configured yet"));

        stop.setOnClickListener(v ->
            status.setText("Status: Stopped"));

        layout.addView(title);
        layout.addView(status);
        layout.addView(start);
        layout.addView(stop);

        setContentView(layout);
    }
}
