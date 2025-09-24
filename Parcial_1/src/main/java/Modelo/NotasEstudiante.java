/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author LENOVO
 */
public class NotasEstudiante {
    private double notaMatematicas;
    private double notaDesarrollo;

    public NotasEstudiante(double notaMatematicas, double notaDesarrollo) {
        this.notaMatematicas = notaMatematicas;
        this.notaDesarrollo = notaDesarrollo;
    }
    
    //getters
    public double getNotaMatematicas(){
    return notaMatematicas;
    }
    public double getNotaDesarrollo(){
    return notaDesarrollo;
    }
    
    @Override
    public String toString(){
    return "Nota Desarrollo: "+notaDesarrollo+" | "
            + "Nota Matematicas:"+notaMatematicas+" | ";
    }
    
}
