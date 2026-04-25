/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorTroca;

import View.Tela1;
import View.Tela2;
import View.Tela3;
import View.Tela4;
import View.Tela5;
import java.awt.Dimension;
import javax.swing.JDesktopPane;


/**
 *
 * @author Discentes
 */
public class Controlador {
    
    JDesktopPane jDesktopPane1;


    public Controlador(JDesktopPane jDeskTopPane) {
        this.jDesktopPane1 = jDeskTopPane;
    }
    
    

    
    
    public void CarregarTela1(){
        jDesktopPane1.removeAll();
        jDesktopPane1.updateUI();
        Dimension resolucao = jDesktopPane1.getSize();
        Tela1 tela1= new Tela1();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktopPane1.add(tela1);
        jDesktopPane1.setVisible(true);
    }
    
public void CarregarTela2(){
        jDesktopPane1.removeAll();
        jDesktopPane1.updateUI();
        Dimension resolucao = jDesktopPane1.getSize();
        Tela2 tela1= new Tela2();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktopPane1.add(tela1);
        jDesktopPane1.setVisible(true);
    }    

public void CarregarTela3(){
        jDesktopPane1.removeAll();
        jDesktopPane1.updateUI();
        Dimension resolucao = jDesktopPane1.getSize();
        Tela3 tela1= new Tela3();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktopPane1.add(tela1);
        jDesktopPane1.setVisible(true);
    }

public void CarregarTela4(){
        jDesktopPane1.removeAll();
        jDesktopPane1.updateUI();
        Dimension resolucao = jDesktopPane1.getSize();
        Tela4 tela1= new Tela4();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktopPane1.add(tela1);
        jDesktopPane1.setVisible(true);
    }

public void CarregarTela5(){
        jDesktopPane1.removeAll();
        jDesktopPane1.updateUI();
        Dimension resolucao = jDesktopPane1.getSize();
        Tela5 tela1= new Tela5();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktopPane1.add(tela1);
        jDesktopPane1.setVisible(true);
    }


}

