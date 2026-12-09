package com.cesur.gestionalumnos;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.service.AlumnoService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Path ruta = Path.of("datos","alumno.txt");
        Scanner sc = new Scanner(System.in);
        AlumnoRepository repository = new AlumnoRepository(ruta);
        AlumnoJsonRepository jsonRepository = new AlumnoJsonRepository();
        AlumnoService service = new AlumnoService(repository,jsonRepository);

        String opt = null;
        String opt2 = null;
        String nombre;
        int edad;
        String ciclo;

        do {

            System.out.println("===== GESTION DE ALUMNOS =====");
            System.out.println();
            System.out.println("1. Registrar Alumno");
            System.out.println("2. Mostrar Alumnos");
            System.out.println("3. Eliminar alumno por nombre");
            System.out.println("4. Exportar alumno a JSON");
            System.out.println("5. Importar alumnos desde JSON");
            System.out.println("6. Salir");
            System.out.println();
            System.out.print("Selecciona una opcion: ");
            opt = sc.nextLine();
            System.out.println();

            if(opt.equals("1")){

                try{
                    System.out.print("Dime el nombre del alumno: ");
                    nombre = sc.nextLine();
                    System.out.println();
                    System.out.print("Dime la edad: ");
                    edad = sc.nextInt();
                    sc.nextLine();
                    System.out.println();
                    System.out.print("Dime el ciclo: ");
                    ciclo = sc.nextLine();

                    service.registrarAlumno(nombre, edad, ciclo);

                    System.out.println("Nombre: " + nombre);
                    System.out.println();
                    System.out.println("Edad: " + edad);
                    System.out.println();
                    System.out.println("Ciclo: " + ciclo);
                    System.out.println();
                    System.out.println("Alumno registrado correctamente");
                
                }catch(IOException e){
                    System.err.println("ERROR: " + e.getMessage());
                }
            }

            if(opt.equals("2")){

                try{

                    ArrayList<Alumno> alumnos = service.listarAlumnos();

                    System.out.println("===== ALUMNOS REGISTRADOS =====");
                    System.out.println();

                    for(Alumno alumno : alumnos){
                        
                        System.out.println(alumno);
                    }

                
                } catch(IOException e){
                    System.err.println("ERROR: " + e.getMessage());
                }

                System.out.println();
            }

            if(opt.equals("3")){

                eliminarAlumno(sc, service);

            }

            if(opt.equals("4")){

                System.out.println("Dime el nombre del archivo: ");
                String nombreArchivo = sc.nextLine();
                
                Path rutaJson = Path.of(nombreArchivo);

                try {
                    
                    service.exportarAlumnos(rutaJson);
                    System.out.println();
                    System.out.println("Alumnos exportados correctamente");
                
                }catch(IOException e){

                    System.out.println("ERROR: " + e.getMessage());

                }

            }

            if(opt.equals("5")){

                do{

                    System.out.println("===== IMPORTAR ALUMNOS =====");
                    System.out.println();
                    System.out.println("1. Añadr alumnos a los existentes");
                    System.out.println("2. Reemplazar todos los alumnos");
                    System.out.println("3. Salir");
                    System.out.println();
                    System.out.print("Selecciona una opcion: ");
                    System.out.println();
                    opt2 = sc.nextLine();

                    switch (opt2) {
                        
                        case "1":
                            try{

                            service.importarAlumnos(ruta);

                            }catch(IOException e){

                                System.err.println("ERROR: " +  e.getMessage());
                            }                            
                            break;
                        
                        case "2":

                            try{

                                String d;

                                System.out.println("Dime el nombre del archivo: ");
                                String nombreArchivo = sc.nextLine();

                                System.out.println("ADVERTENCIA: se reemplazaran todos los alumnos\n¿Deseas continuar? (S/N): ");
                                d = sc.nextLine();

                                if(d.toUpperCase().equals("S")){

                                    service.importarYReemplazar(Path.of(nombreArchivo));
                                    System.out.println("Alumnos importados correctamente");

                                }else{
                                    return;
                                }


                            }catch(IOException e){

                                System.err.println("ERROR: " + e.getMessage());

                            }
                            
                            break;
                        
                    }

                }while(!opt2.equals("3"));


            }
            
        } while (!opt.equals("6"));

        System.out.println("Programa Finallizado");
        sc.close();

        
    }

    private static void eliminarAlumno(Scanner sc, AlumnoService service){

        System.out.println("Dime el nombre del alumno: ");
        String nombre = sc.nextLine();

        try{
            
            boolean r = service.eliminarAlumno(nombre);

            if(r == false){

                System.out.println("No se encontro ningun alumno con ese nombre");

            } else{

                System.out.println("Alumno eliminado correctamente");
            }
        
        } catch(IOException e){System.err.println("ERROR: " + e.getMessage());}

    }
    
}