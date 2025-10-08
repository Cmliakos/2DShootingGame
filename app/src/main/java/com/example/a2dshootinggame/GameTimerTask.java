package com.example.a2dshootinggame;

import java.util.TimerTask;

//Game timer task class
public class GameTimerTask extends TimerTask
{
    private Game game;                  //game model
    private GameView gameView;          //game view

    //Constructor of game timer task class
    public GameTimerTask(Game game, GameView gameView)
    {
        this.game = game;               //set game model

        this.gameView = gameView;       //set game view
    }

    //Run method of game timer task class
    public void run()
    {
        game.update();                    //update game model

        gameView.postInvalidate();        //redraw game view
    }
}

