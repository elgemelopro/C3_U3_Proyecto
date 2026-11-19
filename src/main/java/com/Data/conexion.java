/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Data;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author lilia
 */
public class conexion {
private static final String URL ="jdbc:mysql://127.0.0.1:3306/appempresa";
private static final String USER = "root";
private static final String PASSWORD = "@Saulsalazarg2008"; 

Connection conn = null;

public Connection conectar(){
    try{
    conn = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("CONEXCION ESTABLESIDA");
    }catch(SQLException ex){
                System.out.println("Exeption: " + ex);
    }
    return conn;
}
}
