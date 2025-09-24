/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author LENOVO
 */
public class ApruebaONoAprueba {
    private double definitiva;

    public ApruebaONoAprueba(double definitiva) {
        this.definitiva = definitiva;
    }
    
    public String aprobo (){
    if (definitiva >= 3.5){
    return String.format("El estudiante Aprobó con : %.2f ",definitiva);
    }
    else{
    return String.format("El estudiante NO Aprobó con : %.2f ",definitiva);
            }
    }
    
    @Override
    public String toString(){
    return aprobo();
    }
    
}
