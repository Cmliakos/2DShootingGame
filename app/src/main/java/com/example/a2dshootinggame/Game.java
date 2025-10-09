package com.example.a2dshootinggame;

import android.content.Context;
import android.media.SoundPool;
import android.util.DisplayMetrics;

public class Game {
    //Scene dimensions
    private double sceneWidth;
    private double sceneHeight;

    //Ball coordinates/speed
    private double ballX;
    private double ballY;
    private double ballSpeed;

    //Bullet coordinates/speed
    private double bulletX;
    private double bulletY;
    private double bulletSpeed;

    //Gun coordinates/length
    private double gunLength;
    private double gunX;
    private double gunY;

    //Radius/threshold
    private double radius;
    private double distanceThreshold;

    //State variables
    private boolean fired;
    private boolean hit;

    //Sound variables
    private SoundPool soundPool;
    private int soundId;

    public Game(Context context, SoundPool soundPool, int soundId) {
        //Set sound pool and sound id
        this.soundPool = soundPool;
        this.soundId = soundId;

        //Set scene dimensions
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.sceneWidth = displayMetrics.widthPixels;
        this.sceneHeight = displayMetrics.heightPixels;
        initializeGame();
    }

    //Method updates game model
    public void update() {
        moveBall();

        //If gun is already fired then move bullet
        if (fired)
            moveBullet();

        //If scene is clear create initial game again
        if (sceneClear())
            initializeGame();
    }

    public void fire() {
        if (!fired)
            fired = true;
    }

    private void moveBall() {
        if (!hit) {
            //Move ball down
            ballY = ballY - ballSpeed;
            //Determine whether ball is hit
            hit = decideHit();
            //If ball is hit, play gun shot sound
            if (hit) {
                soundPool.play(soundId, 1, 1, 1, 0, 1);
                ballY = -500; //move ball out of scene
            }
        }
    }

    private void moveBullet() {
        bulletX = bulletX + bulletSpeed;
    }

    private boolean decideHit() {
        //Check distance between bullet and ball
        double dx = ballX - bulletX;
        double dy = ballY - bulletY;
        //Check distance between bullet and ball is less than threshold
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance <= distanceThreshold;
    }

    private boolean sceneClear() {
        //Check ball has gone past bottom boundaries of scene and check bullet has gone past right boundary of scene
        return (ballY < 0 || hit) && bulletX > sceneWidth;
    }

    public double getBallX() {
        return ballX;
    }

    public double getBallY() {
        return ballY;
    }

    public double getBulletX() {
        return bulletX;
    }

    public double getBulletY() {
        return bulletY;
    }

    public double getGunX() {
        return gunX;
    }

    public double getGunY() {
        return gunY;
    }

    public double getRadius() {
        return radius;
    }

    public double getSceneWidth() {
        return this.sceneWidth;
    }

    public double getSceneHeight() {
        return sceneHeight;
    }

    private void initializeGame() {
        //Ball location/speed
        this.ballX = 600 + Math.random() * (sceneWidth - 800);
        this.ballY = sceneHeight - 10;
        this.ballSpeed = 8 + Math.random() * 4;

        //Gun length/angle
        this.gunLength = 150;
        this.gunX = gunLength;
        this.gunY = 50 + Math.random() * ((sceneHeight * 2.0 / 3.0) - 100);

        //Bullet speed
        this.bulletX = gunX;
        this.bulletY = gunY;
        this.bulletSpeed = 40;

        //Bullet/ball radius/threshold
        this.radius = 40;
        this.distanceThreshold = 80;

        //Initial fired/hit
        this.fired = false;
        this.hit = false;
    }
}