package com.example.a2dshootinggame;

import android.content.Context;
import android.media.SoundPool;
import android.util.DisplayMetrics;

public class Game
{
    private Context context;          //application context
    private double sceneWidth;       //width of scene
    private double sceneHeight;      //height of scene

    private double ballX;            //x coordinate of ball
    private double ballY;            //y coordinate of ball
    private double ballSpeed;        //speed of ball

    private double bulletX;          //x coordinate of bullet
    private double bulletY;          //y coordinate of bullet
    private double bulletSpeed;      //speed of bullet

    private double gunLength;        //length of gun
    private double gunX;             //x coordinate of tip of gun
    private double gunY;             //y coordinate of tip of gun

    private double radius;                   //radius of ball/bullet
    private double distanceThreshold;        //closeness threshold of ball/bullet

    private boolean fired;                   //gun fired
    private boolean hit;                     //ball hit

    private SoundPool soundPool;             //sound pool
    private int soundId;                     //sound id

    //Constructor of Game
    public Game(Context context, SoundPool soundPool, int soundId)
    {
        this.context = context;
        //set sound pool and sound id
        this.soundPool = soundPool;
        this.soundId = soundId;

        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.sceneWidth = displayMetrics.widthPixels;     //set scene width
        this.sceneHeight = displayMetrics.heightPixels;   //set scene height
        initializeGame();                                //initialize game
    }

    //Method updates game model
    public void update()
    {
        //move ball
        moveBall();

        //if gun is already fired then move bullet
        if (fired)
            moveBullet();

        //if scene is clear create initial game again
        if (sceneClear())
            initializeGame();
    }

    //Method fires gun
    public void fire()
    {
        //set fired to true
        if (!fired)
            fired = true;
    }

    //Method moves ball
    private void moveBall()
    {
        //if ball is not hit
        if (!hit)
        {
            //move ball down
            ballY = ballY - ballSpeed;
            //determine whether ball is hit
            hit = decideHit();
            //if ball is just hit, play gun shot sound
            if (hit) {
                soundPool.play(soundId, 1, 1, 1, 0, 1);
                ballY = -500; //move ball out of scene
            }
        }
    }


    //Method moves bullet
    private void moveBullet()
    {
        //billet moves horizontally
        bulletX = bulletX + bulletSpeed;
    }

    //Method determines whether bullet has hit ball
    private boolean decideHit()
    {
        //check distance between bullet and ball
        double dx = ballX - bulletX;
        double dy = ballY - bulletY;
        //check distance between bullet and ball is less than threshold
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance <= distanceThreshold;
    }

    //Method determines whether scene is clear
    private boolean sceneClear()
    {
        //check ball has gone past bottom boundaries of scene
        //and check bullet has gone past right boundary of scene
        return (ballY < 0 || hit) && bulletX > sceneWidth;
    }

    //Method returns x coordinate of ball
    public double getBallX()
    {
        return ballX;
    }

    //Method returns y coordinate of ball
    public double getBallY()
    {
        return ballY;
    }

    //Method returns x coordinate of bullet
    public double getBulletX()
    {
        return bulletX;
    }

    //Method returns y coordinate of bullet
    public double getBulletY()
    {
        return bulletY;
    }

    //Method returns x coordinate of tip of gun
    public double getGunX()
    {
        return gunX;
    }

    //Method returns y coordinate of tip of gun
    public double getGunY()
    {
        return gunY;
    }

    //Method returns radius of ball/bullet
    public double getRadius()
    {
        return radius;
    }

    //Method returns width of scene
    public double getSceneWidth()
    {
        return this.sceneWidth;
    }

    //Method returns height of scene
    public double getSceneHeight()
    {
        return sceneHeight;
    }

    private void initializeGame()
    {
        //ball location/speed
        this.ballX = 600 + Math.random() * (sceneWidth - 800);
        this.ballY = sceneHeight - 10;
        this.ballSpeed = 8 + Math.random() * 4;

        //gun length/angle
        this.gunLength = 150;
        this.gunX = gunLength;
        this.gunY = 50 + Math.random() * ((sceneHeight * 2.0 / 3.0) - 100);

        //bullet speed
        this.bulletX = gunX;
        this.bulletY = gunY;
        this.bulletSpeed = 40;

        //bullet/ball radius/threshold
        this.radius = 40;
        this.distanceThreshold = 80;

        //initial fired/hit
        this.fired = false;
        this.hit = false;
    }
}