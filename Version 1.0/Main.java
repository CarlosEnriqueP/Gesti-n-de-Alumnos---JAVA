import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Path ruta = Path.of("datos","alumno.txt");
        Scanner sc = new Scanner(System.in);
        AlumnoRepository repository = new AlumnoRepository(ruta);
        AlumnoService service = new AlumnoService(repository);

        String opt = null;
        String nombre;
        int edad;
        String ciclo;

        do {

            System.out.println("===== GESTION DE ALUMNOS =====");
            System.out.println();
            System.out.println("1. Registrar Alumno");
            System.out.println("2. Mostrar Alumnos");
            System.out.println("3. Buscar Alumno");
            System.out.println("4. Eliminar alumno");
            System.out.println("5. Salir");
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

                System.out.print("Dime el nombre que quieres buscar: ");
                String buscar = sc.nextLine();
                System.out.println();

                try{
                
                    ArrayList<Alumno> alumnos = service.buscarPorAlumnos(buscar);
                    
                    if(alumnos == null){
                        
                        System.out.println("No se han encontrado coincidencias");
                    
                    }else{
                        System.out.println(" ====== RESULTADOS =====");
                        System.out.println();

                        for(Alumno alumno : alumnos){
                            System.out.println(alumno);
                        }

                    }

                    System.out.println();

                }catch(IOException e){
                    System.err.println("ERROR: " + e);
                }

            }

            if(opt.equals("4")){

                eliminarAlumno(sc, service);

            }
            
        } while (!opt.equals("5"));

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
