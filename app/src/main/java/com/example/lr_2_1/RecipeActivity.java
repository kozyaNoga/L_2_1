package com.example.lr_2_1;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;

public class RecipeActivity extends AppCompatActivity {
    private MediaPlayer mStartPlayer, mRepPlayer;
    VideoView videoPlayer;
    private Button playButton, pauseButton, stopButton;
    private int soundRep;

    private RecipeTimer timer1, timer2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recipe);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        Recipe recipe = (Recipe) intent.getSerializableExtra("recipe_obj");
        ArrayList<String> steps = recipe.getSteps();

        TextView rep1 = findViewById(R.id.rep1);
        TextView rep2 = findViewById(R.id.rep2);
        TextView rep3 = findViewById(R.id.rep3);

        TextView tv1 = findViewById(R.id.time1);
        timer1 = new RecipeTimer(this, 300000, tv1, R.raw.low);

        // Инициализация Таймера 2 (10 минут, звук другой - pasta)
        TextView tv2 = findViewById(R.id.time2);
        timer2 = new RecipeTimer(this, 600000, tv2, R.raw.pasta);

        // Кнопки Таймера 1
        findViewById(R.id.time_play1).setOnClickListener(v -> timer1.start());
        findViewById(R.id.time_pause1).setOnClickListener(v -> timer1.pause());
        findViewById(R.id.time_stop1).setOnClickListener(v -> timer1.reset());

        // Условие 3: Корректировка времени (ввод минут)
        EditText edit1 = findViewById(R.id.editTime1);
        findViewById(R.id.editTime_ok1).setOnClickListener(v -> {
            String val = edit1.getText().toString();
            if (!val.isEmpty()) {
                long minutes = Long.parseLong(val);
                timer1.setTime(minutes * 60000); // Переводим в мс
            }
        });

        findViewById(R.id.time_play2).setOnClickListener(v -> timer2.start());
        findViewById(R.id.time_pause2).setOnClickListener(v -> timer2.pause());
        findViewById(R.id.time_stop2).setOnClickListener(v -> timer2.reset());

        // Условие 3: Корректировка времени (ввод минут)
        EditText edit2 = findViewById(R.id.editTime2);
        findViewById(R.id.editTime_ok2).setOnClickListener(v -> {
            String val = edit2.getText().toString();
            if (!val.isEmpty()) {
                long minutes = Long.parseLong(val);
                timer2.setTime(minutes * 60000); // Переводим в мс
            }
        });

        mStartPlayer = MediaPlayer.create(this, R.raw.low);
        if (mStartPlayer != null) {
            mStartPlayer.start();

            mStartPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    stopAndRelease();
                }
            });
        }

        mRepPlayer= MediaPlayer.create(this, recipe.getSoundRep());
        mRepPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                stopPlay();
            }
        });
        playButton = findViewById(R.id.buttonPlay);
        pauseButton = findViewById(R.id.buttonPause);
        stopButton = findViewById(R.id.buttonStop);

        pauseButton.setEnabled(false);
        stopButton.setEnabled(false);

        videoPlayer = findViewById(R.id.videoPlayer);
        Uri myVideoUri= Uri.parse( "android.resource://" + getPackageName() + "/" + R.raw.cookedpasta);
        videoPlayer.setVideoURI(myVideoUri);

        if (steps != null){
            rep1.setText(steps.get(0));
            rep2.setText(steps.get(1));
            rep3.setText(steps.get(2));
        }
    }
    private void stopAndRelease() {
        if (mStartPlayer != null) {
            mStartPlayer.release();
            mStartPlayer = null;
        }
    }
    private void stopPlay(){
        mRepPlayer.stop();
        pauseButton.setEnabled(false);
        stopButton.setEnabled(false);
        try {
            mRepPlayer.prepare();
            mRepPlayer.seekTo(0);
            playButton.setEnabled(true);
        }
        catch (Throwable t) {
            Toast.makeText(this, t.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    public void play(View view){

        mRepPlayer.start();
        playButton.setEnabled(false);
        pauseButton.setEnabled(true);
        stopButton.setEnabled(true);
    }
    public void pause(View view){

        mRepPlayer.pause();
        playButton.setEnabled(true);
        pauseButton.setEnabled(false);
        stopButton.setEnabled(true);
    }
    public void stop(View view){
        stopPlay();
    }
    public void playVideo(View view){
        videoPlayer.start();
    }
    public void pauseVideo(View view){
        videoPlayer.pause();
    }
    public void stopVideo(View view){
        videoPlayer.stopPlayback();
        videoPlayer.resume();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAndRelease();
        if (mRepPlayer.isPlaying()) {
            stopPlay();
        }
    }
}