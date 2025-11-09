/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.parchiss.controller;

import cr.ac.ucr.parchiss.model.*;
import cr.ac.ucr.parchiss.view.model.GUIGame;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author april
 */
public class GameController implements ActionListener{
    
    private Board board;
    private GUIGame guiGame;
    private GameArea gameArea;

    public GameController() {
        this.gameArea =new GameArea();
        this.guiGame=new GUIGame(this);
        this.board=this.gameArea.getBoard();
        this.guiGame.setVisible(true);
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()){
            case "dado":
                System.out.print("Dado");
                break;
            case "jugador 1":
                System.out.print("Dado");

                break;
            case "jugador 2":
                System.out.print("Dado");
                break;
            case "salir":
                System.exit(0);
                break;
        
    }
        }
    
    public void draw(Component c,Graphics g){
        this.board.draw(c, g);
    }
    
}
