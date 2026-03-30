package com.example.lr_2_1;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class RecipeTimer {
    private long totalTime; // Время в миллисекундах
    private long timeLeft;  // Остаток времени
    private boolean isRunning = false;
    private CountDownTimer countDownTimer;

    private TextView display;
    private int endSoundResId;
    private android.content.Context context;

    public RecipeTimer(android.content.Context context, long millis, TextView display, int soundResId) {
        this.context = context;
        this.totalTime = millis;
        this.timeLeft = millis;
        this.display = display;
        this.endSoundResId = soundResId;
        updateText();
    }

    public void start() {
        if (isRunning) return; // Условие 4: невозможно запустить дважды без сброса/паузы

        isRunning = true;
        countDownTimer = new CountDownTimer(timeLeft, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft = millisUntilFinished;
                updateText();

                // Условие 6: Изменение цвета, если осталось менее 1 минуты
                if (timeLeft < 60000) {
                    display.setTextColor(Color.RED);
                } else {
                    display.setTextColor(Color.BLACK);
                }
            }

            @Override
            public void onFinish() {
                isRunning = false;
                timeLeft = 0;
                updateText();
                // Условие 5: Разные звуки об окончании
                MediaPlayer.create(context, endSoundResId).start();
            }
        }.start();
    }

    public void pause() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isRunning = false;
    }

    public void reset() {
        pause();
        timeLeft = totalTime;
        display.setTextColor(Color.BLACK); // Сброс цвета
        updateText();
    }

    // Условие 3: Возможность корректировки времени
    public void setTime(long millis) {
        pause();
        this.totalTime = millis;
        this.timeLeft = millis;
        updateText();
    }

    private void updateText() {
        NumberFormat f = new DecimalFormat("00");
        long hour = (timeLeft / 3600000) % 24;
        long min = (timeLeft / 60000) % 60;
        long sec = (timeLeft / 1000) % 60;
        display.setText(f.format(hour) + ":" + f.format(min) + ":" + f.format(sec));
    }
}
