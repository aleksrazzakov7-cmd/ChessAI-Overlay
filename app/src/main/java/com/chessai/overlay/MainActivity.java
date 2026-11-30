
package com.chessai.overlay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(12, 16, 15));

        TextView title = new TextView(this);
        title.setText("♟ CHESS AI");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView info = new TextView(this);
        info.setText("SMART CHESS ASSISTANT\n\nStockfish Engine\nBest Move Detection\nGreen Move Arrow");
        info.setTextSize(17);
        info.setTextColor(Color.LTGRAY);
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 30, 0, 30);

        Button start = new Button(this);
        start.setText("ЗАПУСТИТЬ ПОМОЩНИКА");

        Button stop = new Button(this);
        stop.setText("ОСТАНОВИТЬ");

        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent intent = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
                );
                startActivity(intent);
                return;
            }

            startService(new Intent(this, OverlayService.class));
        });

        stop.setOnClickListener(v ->
            stopService(new Intent(this, OverlayService.class))
        );

        layout.addView(title);
        layout.addView(info);
        layout.addView(start);
        layout.addView(stop);

        setContentView(layout);
    }
}
