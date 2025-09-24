/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author LENOVO
 */
public class NotaEstudianteDefinitivaTest {
    @Test
    public void testCalculoDefinitiva(){
        double notaDesarrollo = 3.0;
        double notaMatematicas = 5.0;
        
        
        NotaEstudianteDefinitiva notaFinal = new NotaEstudianteDefinitiva(notaDesarrollo, notaMatematicas);
        double resultado = notaFinal.getDefinitiva();
        
        double esperado= (3.0 * 0.55) + (5.0 * 0.45);
        assertEquals(esperado,resultado, 0.01);
    }

}




