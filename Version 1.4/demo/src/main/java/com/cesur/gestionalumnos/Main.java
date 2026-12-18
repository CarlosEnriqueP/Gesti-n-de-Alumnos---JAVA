package com.cesur.gestionalumnos;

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

        do {

            desplegarMenu();
            System.out.print("Selecciona una opcion: ");
            opt = sc.nextLine();
            System.out.println();

            switch(opt){

                case "0":
                    break;

                case "1":
                    registrarAlumno(sc, service);
                    break;
                
                case "2":
                    mostrarAlumnos(service);
                    break;

                case "3":
                    eliminarAlumno(sc, service);
                    break;
                
                case "4":
                    exportarAlumnos(sc, service);
                    break;

                case "5":
                    mostrarMenu();
                    System.out.print("Selecciona una opcion: ");
                    opt2 = sc.nextLine();

                    if(opt2.equals("1")){
                        añadirAlumno(sc,service);
                    }

                    if(opt2.equals("2")){
                        importarYReemplazar(sc, service);
                    }

                    break;

                case "6":
                    buscarAlumnosPorCiclo(sc, service);
                    break;

                case "7":
                    modificarAlumno(service, sc);
                    break;

                case "8":
                    exportarAlumnos(sc, service);
                    break;
                
                case "9":
                    mostrarEstadistica(service);
                    break;
            }
    
        } while (!opt.equals("0"));

        System.out.println("Programa Finallizado");
        sc.close();

        
    }

    private static void desplegarMenu(){

        System.out.println("===== GESTION DE ALUMNOS =====");
        System.out.println("1. Registrar alumno");
        System.out.println("2. Mostrar alumnos");
        System.out.println("3. Eliminar alumno por nombre");
        System.out.println("4. Exportar alumnos a JSON");
        System.out.println("5. Importar alumnos desde JSON");
        System.out.println("6. Buscar alumnos por ciclo");
        System.out.println("7. Modificar alumno por nombre");
        System.out.println("8. Exportar alumnos por ciclo a JSON");
        System.out.println("9. Mostrar estadisticas");
        System.out.println("0. Salir");

    }

    private static void registrarAlumno(Scanner sc, AlumnoService service){

        try{

            System.out.print("Dime el nombre del alumno: ");
            String nombre = sc.nextLine();

            System.out.println();
            System.out.print("Dime la edad: ");
            int edad = sc.nextInt();

            sc.nextLine();

            System.out.println();
            System.out.print("Dime el ciclo: ");
            String ciclo = sc.nextLine();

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

    private static void mostrarAlumnos(AlumnoService service){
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

    private static void exportarAlumnos(Scanner sc, AlumnoService service){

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

    private static void mostrarMenu(){

        System.out.println("===== IMPORTAR ALUMNOS =====");
        System.out.println();
        System.out.println("1. Añadir alumnos a los existentes");
        System.out.println("2. Reemplazar todos los alumnos");
        System.out.println("3. Salir");
        System.out.println();

    }

    private static void añadirAlumno(Scanner sc, AlumnoService service){

        try {

            System.out.println("Dime el nombre del archivo JSON: ");
            String nombreArchivo = sc.nextLine();

            Path rutaJson = Path.of(nombreArchivo);

            service.importarAlumnos(rutaJson);

            System.out.println("Alumnos importados correctamente");

        } catch(IOException e) {

            System.err.println("ERROR: " + e.getMessage());

        }

    }

    private static void importarYReemplazar(Scanner sc, AlumnoService service){

        try{

            String d;

            System.out.println("Dime el nombre del archivo: ");
            String nombreArchivo = sc.nextLine();

            System.out.println("ADVERTENCIA: se reemplazaran todos los alumnos\n¿Deseas continuar? (S/N): ");
            d = sc.nextLine();

            if(d.toUpperCase().equals("S")){

                service.importarYReemplazar(Path.of(nombreArchivo));
                System.out.println("Alumnos importados correctamente");

            }

        }catch(IOException e){

            System.err.println("ERROR: " + e.getMessage());

        }

    }

    private static void buscarAlumnosPorCiclo(Scanner sc, AlumnoService service){

        try{

            System.out.print("Dime el ciclo: ");
            String c = sc.nextLine().trim().toUpperCase();

            System.out.println("-----------------------");
            System.out.println("Alumnos encontrados: ");
            System.out.println();

            ArrayList<Alumno> alumnos = service.buscarAlumnosPorCiclo(c);

            for(Alumno a : alumnos){

                System.out.println(a);
            }

            System.out.println();

        }catch(IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }

    }

    public static void modificarAlumno(AlumnoService service, Scanner sc) {

        System.out.println("Introduce el nombre del alumno que quieres modificar:");
        String nombre = sc.nextLine();

        System.out.println("Introduce el nuevo nombre:");
        String nuevoNombre = sc.nextLine();

        System.out.println("Introduce la nueva edad:");
        int nuevaEdad = Integer.parseInt(sc.nextLine());

        System.out.println("Introduce el nuevo ciclo:");
        String nuevoCiclo = sc.nextLine();

        try{
            boolean modificado = service.modificarAlumno(
                    nombre, nuevoNombre, nuevaEdad, nuevoCiclo
            );

            if (modificado) {
                System.out.println("Alumno modificado correctamente.");
            } else {
                System.out.println("No se ha encontrado el alumno.");
            }
        }catch(IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    public static void exportarPorCiclo(AlumnoService service, Scanner sc) {

        System.out.println("Introduce el ciclo formativo:");
        String ciclo = sc.nextLine();

        System.out.println("Introduce la ruta del archivo JSON:");
        String ruta = sc.nextLine();

        try{
            boolean exportado = service.exportarAlumnosPorCiclo(ciclo, Path.of(ruta));

            if (exportado) {
                System.out.println("Alumnos exportados correctamente.");
            } else {
                System.out.println("No existen alumnos de ese ciclo o no se pudo exportar.");
            }

        }catch(IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    private static void mostrarEstadistica(AlumnoService service){

        try{
            
            service.mostrarEstadistica();

        }catch(IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }
    
}