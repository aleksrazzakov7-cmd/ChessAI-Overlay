
package com.chessai.overlay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(28, 28, 28, 28);
        layout.setBackgroundColor(Color.rgb(12, 16, 15));

        TextView title = new TextView(this);
        title.setText("♟ CHESS AI");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView description = new TextView(this);
        description.setText(
            "SMART CHESS ASSISTANT\n\n" +
            "Stockfish Engine\n" +
            "Best Move Detection\n" +
            "Green Move Arrow"
        );
        description.setTextSize(17);
        description.setTextColor(Color.LTGRAY);
        description.setGravity(Gravity.CENTER);
        description.setPadding(0, 30, 0, 35);

        Button permission = new Button(this);
        permission.setText("РАЗРЕШИТЬ ОВЕРЛЕЙ");

        permission.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        layout.addView(title);
        layout.addView(description);
        layout.addView(permission);

        setContentView(layout);
    }
}
