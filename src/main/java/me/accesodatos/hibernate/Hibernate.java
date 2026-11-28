/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import me.accesodatos.hibernate.modelo.Alumno;

/**
 *
 * @author fperez
 */
public class Hibernate {

    private static final Logger LOGGER = Logger.getLogger(Hibernate.class.getName());
    private static final Path DATOS = Paths.get("datos/alumnos.csv");

    public static void main(String[] args) {

        String nombrePU = "hibernate_pu"; //Nombre de la Persistence Unit
        String msg; //LOGGER msg
        // lectura de arguments
        Path ruta = (args.length > 0) ? Paths.get(args[0]) : DATOS;

        File fichero = new File(ruta.toString());

        if (!fichero.exists()) {
            msg = String.format("El fichero: %s NO EXISTE!", ruta.toString());
            LOGGER.warning(msg);
            System.exit(0);
        }

        //Leemos el fichero de datos
        msg = String.format("Lectura del fichero: %s", fichero.getAbsolutePath());
        LOGGER.info(msg);
        List<Alumno> alumnos = leerFicheroDatos(fichero.getAbsolutePath());

        //Ingesta del fichero Alumnos en Base de Datos
        EntityTransaction transaccion = null; //Para ser usado en catch
        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU); 
                EntityManager em = emf.createEntityManager();) {
            
            transaccion = em.getTransaction();
            transaccion.begin();

            for (Alumno alumno: alumnos){
                em.persist(alumno);
            }
            transaccion.commit();

        } catch (Exception e) {
            if(transaccion != null && transaccion.isActive()){
                transaccion.rollback();
            }
            e.printStackTrace();
        } 

        System.out.println("(wip) Trabajando en el programa");
    }

    public static List<Alumno> leerFicheroDatos(String rutaFichero) {
        return leerFicheroDatos(rutaFichero, true);
    }

    public static List<Alumno> leerFicheroDatos(String rutaFichero,
            boolean primerLineaCabecera) {
        List<Alumno> alumnos = new ArrayList<Alumno>();

        try (
                BufferedReader br = new BufferedReader(new FileReader(rutaFichero))) {

            String linea;
            boolean esCabecera = primerLineaCabecera;

            while ((linea = br.readLine()) != null) {
                //Saltamos la primera linea
                if (esCabecera) {
                    esCabecera = false;
                    continue;
                }

                //Saltamos lineas vacias
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String datos[] = linea.split(",");

                //Comprobamos longitud registro es igual num param constructor
                if (datos.length == 3) {
                    String nombre = datos[0].trim();
                    String appelidos = datos[1].trim();
                    String correoElectronico = datos[2].trim();
                    alumnos.add(new Alumno(nombre, appelidos,
                            correoElectronico));
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return alumnos;
    }
}
