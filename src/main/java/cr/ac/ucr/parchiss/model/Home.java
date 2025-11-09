/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.parchiss.model;


/**
 *
 * @author april
 */
public class Home {
    private String color;
    private Piece [] pieces;
    
    public Home(String color){
        this.color=color;
        this.pieces=new Piece[4];
    }

    Home(Square color1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void setPiece(int index,Piece piece){
        this.pieces[index]=piece;
    }
    
    public  Piece getPiece(int index){
        return this.pieces [index];
        
    }
    
    public int getLength(){
        return this.pieces.length;
    }
}
