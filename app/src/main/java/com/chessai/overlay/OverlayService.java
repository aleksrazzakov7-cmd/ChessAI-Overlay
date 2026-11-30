
package com.chessai.overlay;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

public class OverlayService extends Service {

    private WindowManager manager;
    private TextView button;
    private WindowManager.LayoutParams params;

    @Override
    public void onCreate() {
        super.onCreate();

        manager = (WindowManager) getSystemService(WINDOW_SERVICE);

        button = new TextView(this);
        button.setText("♟");
        button.setTextSize(27);
        button.setTextColor(Color.WHITE);
        button.setGravity(Gravity.CENTER);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(20, 150, 75));
        bg.setCornerRadius(100);
        button.setBackground(bg);

        params = new WindowManager.LayoutParams(
            65,
            65,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 30;
        params.y = 300;

        button.setOnTouchListener(new View.OnTouchListener() {
            private int startX, startY;
            private float touchX, touchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = params.x;
                        startY = params.y;
                        touchX = event.getRawX();
                        touchY = event.getRawY();
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        params.x = startX + (int)(event.getRawX() - touchX);
                        params.y = startY + (int)(event.getRawY() - touchY);
                        manager.updateViewLayout(button, params);
                        return true;

                    case MotionEvent.ACTION_UP:
                        if (Math.abs(event.getRawX() - touchX) < 10 &&
                            Math.abs(event.getRawY() - touchY) < 10) {
                            Toast.makeText(
                                OverlayService.this,
                                "Chess AI: анализ доски пока не подключён",
                                Toast.LENGTH_SHORT
                            ).show();
                        }
                        return true;
                }
                return false;
            }
        });

        manager.addView(button, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (button != null) {
            manager.removeView(button);
            button = null;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
