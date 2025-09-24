/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author LENOVO
 */
public class NotaEstudianteDefinitiva {
    private double definitiva; 
    
    public  NotaEstudianteDefinitiva (double notaDesarrollo, double notaMatematicas){
    this.definitiva=((notaDesarrollo*0.55) + (notaMatematicas)*0.45);
    }
    
    public double getDefinitiva(){
    return definitiva;
    }
    
    @Override
    public String toString(){
        return String.format("Nota definitiva: %.2f ", definitiva);
        
    
    }
}
