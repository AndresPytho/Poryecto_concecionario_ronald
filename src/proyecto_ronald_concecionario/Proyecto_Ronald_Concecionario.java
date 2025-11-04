/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_ronald_concecionario;

import Vista.Iniciar_sesion;

/**
 *
 * @author Asus
 */
public class Proyecto_Ronald_Concecionario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            // 🛑 Inicia en la ventana de Login
            new Iniciar_sesion().setVisible(true); 
        });
    }
    
}
