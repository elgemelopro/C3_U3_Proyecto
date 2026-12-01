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
import com.model.producto;

/**
 *
 * @author lilia
 */
public class productoDAO {
conexion miconexion = new conexion();
public List<producto> consultar(){
    
    List<producto> lista = new ArrayList<>();
    String sql = "select * from productos ORDER BY idProducto";
    
    try{
        
        Connection con = miconexion.conectar();
        PreparedStatement ps = con.prepareCall(sql);
        ResultSet rs = ps.executeQuery();
        
        while(rs.next()){
            
            producto p = new producto();
            p.setIdProducto(rs.getInt("idProducto"));
            p.setNombre(rs.getString("nombre"));
            p.setDescripcion(rs.getString("descripcion"));
            p.setPrecio(rs.getFloat("precio"));
            p.setCantidad(rs.getInt("cantidad"));
            
            lista.add(p);
        }   
    }catch(SQLException ex){
        
        System.out.println("Exception:" + ex.toString());
    }
     return lista;
}
public void guardar(producto Producto){
        String sql = "insert into productos"
                + "(nombre, descripcion, precio, cantidad)"
                + "values(?,?,?,?);";
        
        try{
            Connection con = miconexion.conectar();
            PreparedStatement ps= con.prepareStatement(sql);
            
            ps.setString(1, Producto.getNombre());
            ps.setString(2, Producto.getDescripcion());
            ps.setFloat(3, Producto.getPrecio());
            ps.setInt(4, Producto.getCantidad());
          //ps.setFloat(5, Producto.getTotal());
          System.out.println("SQL: "+ ps.toString());
            ps.executeUpdate();
            
        }catch(SQLException ex) {
            System.out.println("Exceptioon:" + ex.toString());
        }
    }
public void eliminar(int idProducto){
    String sql = "delete from productos where idProducto = ?";
    
    try{
            Connection con = new conexion().conectar();
            PreparedStatement ps = con.prepareStatement(sql);            
            ps.setInt(1, idProducto);
            ps.executeUpdate();
            
        }catch(SQLException ex){
            System.out.println("Exception:" + ex.toString());
        }
}
public void actualizar(producto Producto){
        String sql = " update productos set" +
                        " nombre = ?," +
                        " descripcion = ?," +
                        " precio = ?," +
                        " cantidad = ? where idProducto = ?;";    
        try{
            Connection con = new conexion().conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, Producto.getNombre());
            ps.setString(2, Producto.getDescripcion());
            ps.setFloat(3, Producto.getPrecio());
            ps.setInt(4, Producto.getCantidad());
            ps.setInt(5, Producto.getIdProducto());
            
            System.out.println("SQL: "+ ps.toString());
            
            ps.executeUpdate();
            
        }catch(SQLException ex) {
            System.out.println("Exception: " + ex.toString());
        }        
    }
    
}
