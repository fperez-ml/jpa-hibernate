/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.matriculacion;

import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;

/**
 *
 * @author fperez
 */
public class SimulacionMatriculacion {
    
    private static String modulosMatriculados[] = {"0486", "0488"};
    private static String correoElectronicoAlumnoAMatricular = "carlos.mendoza@example.com";
    
    public static void simulacionMatriculacion(String nombre_pu) {

        
        MatriculacionServicio ms = new MatriculacionServicio(nombre_pu);
        Alumno alumno = ms.buscarAlumnoPorCorreo(correoElectronicoAlumnoAMatricular);

        System.out.printf("\n\n --- Resultado ---\n\nAlumno: %s\n\n", alumno);
        for (String m : modulosMatriculados) {
            Modulo modulo = ms.buscarModuloPorCodigo(m);
            System.out.printf("\tMatriculado en el Modulo: %s\n", modulo);
            ms.matriculacion(modulo, alumno);
        }

    }

}
