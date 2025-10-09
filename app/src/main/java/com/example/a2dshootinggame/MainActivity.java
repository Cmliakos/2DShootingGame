package com.example.a2dshootinggame;

import android.os.Bundle;
import java.util.Timer;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.media.SoundPool;
import androidx.annotation.NonNull;

//Main program
public class MainActivity extends Activity
{
    private Game game;                         //game model
    private GameView gameView;                 //game view
    private GestureDetector gestureDetector;   //gesture detector

    //Main screen
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        //create sound pool builder, sound pool, sound id
        SoundPool.Builder soundPoolBuilder = new SoundPool.Builder();
        SoundPool soundPool = soundPoolBuilder.build();
        int soundId = soundPool.load(this, R.raw.explosion, 1);

        //create game model
        game = new Game(getApplicationContext(), soundPool, soundId);

        //create game view and display it
        gameView = new GameView(this, game);
        setContentView(gameView);

        //schedule animation
        Timer timer = new Timer();
        GameTimerTask task = new GameTimerTask(game, gameView);
        timer.schedule(task, 5000, 20);

        //create gesture detector and attach event handler to it
        TouchHandler temp = new TouchHandler();
        gestureDetector = new GestureDetector(this, temp);
    }

    //Event handler of touch event
    public boolean onTouchEvent(MotionEvent event)
    {
        //pass touch event to gesture detector
        gestureDetector.onTouchEvent(event);

        return true;
    }

    //Gesture detector class
    private class TouchHandler extends GestureDetector.SimpleOnGestureListener
    {
        //Event handler of single tap event
        public boolean onSingleTapConfirmed(@NonNull MotionEvent event)
        {
            //fire gun
            game.fire();

            return true;
        }
    }
}
