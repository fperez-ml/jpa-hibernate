/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.modelo;

/**
 *
 * @author fperez
 */

import jakarta.persistence.*;

@Entity
@Table(name="alumnos", schema="hibernate_db")
public class Alumno {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id", nullable=false)
    private int id;
    
    @Basic
    @Column(name="nombre", nullable=false, length=25)
    private String nombre;
    
    @Basic
    @Column(name="apellidos", nullable=false, length=50)
    private String apellidos;
    
    @Basic
    @Column(name="correoElectronico", nullable=false, unique=true, length=50)    
    private String correoElectronico;

    public Alumno(String nombre, String apellidos, String correoElectronico) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    @Override
    public String toString(){
        String result;
        
        result = String.format("Alumno: %s %s - Correo Electónico: %s",this.nombre, this.apellidos, this.correoElectronico);
        
        return result;
    }
}
