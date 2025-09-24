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
public class ApruebaONoApruebaTest {
    @Test
    public void testEstudianteAprueba(){
        double definitiva = 4.0;
        
        ApruebaONoAprueba resultado = new ApruebaONoAprueba(definitiva);
        
        assertTrue(resultado.aprobo().contains("Aprobó"));
    }
    @Test
    public void testEstudianteNoAprueba(){
        double definitiva= 3.0;
        
        ApruebaONoAprueba resultado = new ApruebaONoAprueba(definitiva);
        
        assertTrue(resultado.aprobo().contains("NO Aprobó"));
        
        
    }


}