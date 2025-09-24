/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author LENOVO
 */
public class Estudiante {

    private String nombre;
    private int codigo;
    private double definitiva;


    public Estudiante(String nombre, int codigo) {
        this.nombre = nombre;
        this.codigo = codigo;

    }
    //getters 
    public String getNombre(){
    return nombre;
    }
    
    public int getCodigo(){
    return codigo;
    }
    
    public double getDefinitiva(){
    return definitiva;
    }
    
    public void setDefinitiva(double definitiva){
        this.definitiva=definitiva;
    }

    @Override
    public String toString() {
        return  "Nombre del estudiante:" + nombre + " | "
                + "Codigo del estudiante: " + codigo + " | ";
       
    }

}
