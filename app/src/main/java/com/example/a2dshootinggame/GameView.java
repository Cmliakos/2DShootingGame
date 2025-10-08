package com.example.a2dshootinggame;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.graphics.Canvas;

//Game view class
public class GameView extends View
{
    private Game game;                   //game model

    //Constructor of Game view class
    public GameView(Context context, Game game)
    {
        super(context);

        this.game = game;               //set game model
    }

    //Method draws scene
    public void onDraw(Canvas canvas)
    {
        double sceneWidth = game.getSceneWidth();  //get scene dimensions
        double sceneHeight = game.getSceneHeight();
        double ballX = game.getBallX();           //get location of ball
        double ballY = game.getBallY();
        double bulletX = game.getBulletX();       //get location of bullet
        double bulletY = game.getBulletY();
        double gunX = game.getGunX();             //get location of gun
        double gunY = game.getGunY();
        double radius = game.getRadius();         //get radius of ball/bullet

        Paint paint = new Paint();

        //draw background
        paint.setColor(Color.parseColor("#AAAAAA"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(0, 0, (float)sceneWidth, (float)sceneHeight, paint);

        //draw ball
        paint.setColor(Color.parseColor("#006600"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle((float)ballX, (float)(sceneHeight - ballY), (float)radius, paint);

        //draw bullet
        paint.setColor(Color.parseColor("#660000"));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle((float)bulletX, (float)(sceneHeight - bulletY), (float)radius, paint);

        //draw gun
        paint.setColor(Color.parseColor("#660000"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(30);
        canvas.drawLine(0, (float)(sceneHeight - gunY), (float)gunX, (float)(sceneHeight - gunY), paint);
    }
}