/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.view;
import com.Data.conexion;

/**
 *
 * @author lilia
 */
public class principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       conexion miConexion = new conexion();
       
       miConexion.conectar();
        
        
    }
    
}
