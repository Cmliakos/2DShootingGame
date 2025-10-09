package com.example.a2dshootinggame;

import java.util.TimerTask;

public class GameTimerTask extends TimerTask {
    private Game game;
    private GameView gameView;

    //Constructor of game timer task class
    public GameTimerTask(Game game, GameView gameView) {
        this.game = game;
        this.gameView = gameView;
    }

    //Run method of game timer task class
    public void run() {
        //Update game model
        game.update();
        //Redraw game view
        gameView.postInvalidate();
    }
}

