/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;



/**
 *
 * @author lilia
 */
public class personal {
    private int idPersona;
    private String nombre;
    private String apellido;
    private String correo;
    private String f_nac;
    private String sexo;

    public personal() {
    }

    public personal(int idPersona, String nombre, String apellido, String correo, String f_nac, String sexo) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.f_nac = f_nac;
        this.sexo = sexo;
    }

    public int getIdPersona() {
        return idPersona;
    }public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getF_nac() {
        return f_nac;
    }public void setF_nac(String f_nac) {
        this.f_nac = f_nac;
    }

    public String getSexo() {
        return sexo;
    }public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    
    public int calcularEdad (){
LocalDate fechaNacimiento = LocalDate.parse(f_nac);
    return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
    
    
}
