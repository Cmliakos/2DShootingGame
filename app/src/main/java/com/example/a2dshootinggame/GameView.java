package com.example.a2dshootinggame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.graphics.Canvas;

//Game view class
@SuppressLint("ViewConstructor")
public class GameView extends View {
    private final Game game;

    //Constructor of Game view class
    public GameView(Context context, Game game) {
        super(context);
        this.game = game;
    }

    //Method draws scene
    public void onDraw(Canvas canvas) {
        //Scene Dimensions
        double sceneWidth = game.getSceneWidth();
        double sceneHeight = game.getSceneHeight();

        //Ball Location
        double ballX = game.getBallX();
        double ballY = game.getBallY();

        //Bullet Location
        double bulletX = game.getBulletX();
        double bulletY = game.getBulletY();

        //Gun Location
        double gunX = game.getGunX();
        double gunY = game.getGunY();

        //Radius of Ball/Bullet
        double radius = game.getRadius();

        @SuppressLint("DrawAllocation") Paint paint = new Paint();

        //Draw background
        paint.setColor(Color.parseColor("#AAAAAA"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(0, 0, (float) sceneWidth, (float) sceneHeight, paint);

        //Draw ball
        paint.setColor(Color.parseColor("#006600"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle((float) ballX, (float) (sceneHeight - ballY), (float) radius, paint);

        //Draw bullet
        paint.setColor(Color.parseColor("#660000"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle((float) bulletX, (float) (sceneHeight - bulletY), (float) radius, paint);

        //Draw gun
        paint.setColor(Color.parseColor("#660000"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(30);
        canvas.drawLine(0, (float) (sceneHeight - gunY), (float) gunX, (float) (sceneHeight - gunY), paint);
    }
}