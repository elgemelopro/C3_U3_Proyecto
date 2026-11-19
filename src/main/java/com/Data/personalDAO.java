/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.model.personal;

/**
 *
 * @author lilia
 */
public class personalDAO {
        conexion miConexion = new conexion();
    public List <personal> consultar (){
        
        List <personal> lista = new ArrayList<>();
        String sql = "select * from personal ORDER BY idPersona;";
        
        
        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement (sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()){
                personal p = new personal();
                p.setIdPersona(rs.getInt("idPersona"));
                p.setNombre(rs.getString("nombre"));
                p.setApellido(rs.getString("apellido"));
                p.setCorreo(rs.getString("correo"));
                p.setF_nac(rs.getString("f_nac"));
                p.setSexo(rs.getString("sexo"));
                
                lista.add(p);                                                
            }
                        
        }catch(SQLException ex){
            System.out.println("Exception:" + ex.toString());            
        }        
        return lista;
    }
    public void guardar(personal persona){
        String sql = "insert into personal"
                + "(nombre, apellido, correo, f_nac, sexo)"
                + "values(?,?,?,?,?);";
        
        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps= con.prepareStatement(sql);
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getCorreo());
            ps.setDate(4, java.sql.Date.valueOf(persona.getF_nac()));
            ps.setString(5, persona.getSexo());  
            
            System.out.println("SQL: "+ ps.toString());
            ps.executeUpdate();
            
        }catch(SQLException ex) {
            System.out.println("Exceptioon:" + ex.toString());
        }
    }
   public void eliminar(int idPersona){
        String sql= "delete from personal where idPersona = ?";
        
        try{
            Connection con = new conexion().conectar();
            PreparedStatement ps = con.prepareStatement(sql);            
            ps.setInt(1, idPersona);
            ps.executeUpdate();
            
        }catch(SQLException ex){
            System.out.println("Exception:" + ex.toString());
        }
    }   
    public void actualizar(personal persona){
        String sql = " update personal set" +
                        " nombre = ?," +
                        " apellido = ?," +
                        " correo = ?," +
                        " f_nac = ?," +
                        " sexo = ? where idPersona = ?;";    
        try{
            Connection con = new conexion().conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getCorreo());
            ps.setDate(4, java.sql.Date.valueOf(persona.getF_nac()));
            ps.setString(5, persona.getSexo());
            ps.setInt(6, persona.getIdPersona());
            
            System.out.println("SQL: "+ ps.toString());
            
            ps.executeUpdate();
            
        }catch(SQLException ex) {
            System.out.println("Exception: " + ex.toString());
        }        
    }    
}

