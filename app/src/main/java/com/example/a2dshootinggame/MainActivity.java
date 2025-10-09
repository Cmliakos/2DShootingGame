package com.example.a2dshootinggame;

import android.os.Bundle;

import java.util.Timer;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.media.SoundPool;

import androidx.annotation.NonNull;

public class MainActivity extends Activity {
    private Game game;
    private GameView gameView;
    private GestureDetector gestureDetector;

    //Main screen
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Sound setup
        SoundPool.Builder soundPoolBuilder = new SoundPool.Builder();
        SoundPool soundPool = soundPoolBuilder.build();
        int soundId = soundPool.load(this, R.raw.explosion, 1);

        //Game setup
        game = new Game(getApplicationContext(), soundPool, soundId);

        //Game view setup
        gameView = new GameView(this, game);
        setContentView(gameView);

        //Animate the game
        Timer timer = new Timer();
        GameTimerTask task = new GameTimerTask(game, gameView);
        timer.schedule(task, 5000, 20);

        //Gesture detector setup
        TouchHandler temp = new TouchHandler();
        gestureDetector = new GestureDetector(this, temp);
    }

    public boolean onTouchEvent(MotionEvent event) {
        gestureDetector.onTouchEvent(event);
        return true;
    }

    //Gesture detector
    private class TouchHandler extends GestureDetector.SimpleOnGestureListener {
        public boolean onSingleTapConfirmed(@NonNull MotionEvent event) {
            game.fire();
            return true;
        }
    }
}
