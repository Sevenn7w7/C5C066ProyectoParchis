/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.ucr.parchiss.controller;

import cr.ac.ucr.parchiss.view.model.GUIPrincipal;
import java.awt.event.ActionListener;

import java.awt.event.ActionListener;

import java.awt.event.ActionListener;

import java.awt.event.ActionListener;

import java.awt.event.ActionListener;

/**
 *
 * @author april
 */

public class PrincipalController implements ActionListener {

    private GUIPrincipal guiPrincipal;

    public PrincipalController() {
        guiPrincipal = new GUIPrincipal(this);
        guiPrincipal.setVisible(true);
     
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {

            case "Jugar":
                guiPrincipal.setVisible(false);
                controladorJuego = new ControladorJuego(guiPrincipal);
                break;
                

            case "Salir":
                System.exit(0);
                break;

        }
    }


}
