/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.uao.parcial_1;

import Modelo.Estudiante;
import Modelo.NotasEstudiante;
import Modelo.NotaEstudianteDefinitiva;
import Modelo.ApruebaONoAprueba;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        int maxEstudiantes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad máxima de estudiantes: "));
        String[] estudiantesCompletos = new String[maxEstudiantes];
        double[] notasDefinitivas = new double[maxEstudiantes]; // arreglo para guardar definitivas
        int contador = 0;

        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "===== MENÚ =====\n"
                    + "1. Crear estudiante y agregar notas\n"
                    + "2. Listar todos los estudiantes (ordenados por definitiva)\n"
                    + "3. Salir\n"
                    + "Seleccione una opción:"
            ));

            switch (opcion) {
                case 1:
                    if (contador < maxEstudiantes) {
                        // Crear estudiante
                        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante:");
                        int codigo;
                        do{
                         codigo= Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código del estudiante:"));
                         if (codigo<=21000){
                             JOptionPane.showMessageDialog(null,"El codigo del estudiante debe ser mayor a 21000");
                         
                         }
                        }while (codigo <=21000);
                        Estudiante est = new Estudiante(nombre, codigo);

                        // Agregar notas
                        double notaDes = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota de Desarrollo (0.0 - 5.0):"));
                        double notaMat = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota de Matemáticas (0.0 - 5.0):"));

                        NotasEstudiante notas = new NotasEstudiante(notaMat, notaDes);
                        NotaEstudianteDefinitiva notaFinal = new NotaEstudianteDefinitiva(notas.getNotaDesarrollo(), notas.getNotaMatematicas());
                        est.setDefinitiva(notaFinal.getDefinitiva());
                        ApruebaONoAprueba resultado = new ApruebaONoAprueba(notaFinal.getDefinitiva());

                        // Guardar en el arreglo
                        estudiantesCompletos[contador]
                                = est.toString() + "\n"
                                + notas.toString() + " | "
                                + notaFinal.toString() + " | "
                                + resultado.aprobo();

                        notasDefinitivas[contador] = notaFinal.getDefinitiva(); // guardamos definitiva
                        contador++;

                        JOptionPane.showMessageDialog(null, "✅ Estudiante agregado correctamente.");
                    } else {
                        JOptionPane.showMessageDialog(null, "⚠️ No se pueden agregar más estudiantes.");
                    }
                    break;

                case 2:
                    if (contador == 0) {
                        JOptionPane.showMessageDialog(null, "⚠️ No hay estudiantes registrados.");
                    } else {
                        // Ordenamiento manual de menor a mayor usando selección
                        String lista = "📋 LISTA ORDENADA POR DEFINITIVA:\n\n";
                        boolean[] usados = new boolean[contador]; // para no repetir

                        for (int i = 0; i < contador; i++) {
                            int indiceMenor = -1;
                            double menorNota = 6.0; // mayor que cualquier nota posible

                            for (int j = 0; j < contador; j++) {
                                if (!usados[j] && notasDefinitivas[j] < menorNota) {
                                    menorNota = notasDefinitivas[j];
                                    indiceMenor = j;
                                }
                            }

                            if (indiceMenor != -1) {
                                lista += "Estudiante #" + (i + 1) + ":\n"
                                        + estudiantesCompletos[indiceMenor]
                                        + "\n----------------------\n";
                                usados[indiceMenor] = true; // marcamos como ya listado
                            }
                        }

                        JOptionPane.showMessageDialog(null, lista);
                    }
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "👋 Saliendo del programa...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "❌ Opción no válida.");
            }

        } while (opcion != 3);
    }
}
