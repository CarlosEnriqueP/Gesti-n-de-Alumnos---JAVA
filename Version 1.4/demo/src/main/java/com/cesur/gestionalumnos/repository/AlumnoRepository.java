package com.cesur.gestionalumnos.repository;

import com.cesur.gestionalumnos.model.Alumno;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class AlumnoRepository {

    private Path ruta;

    public AlumnoRepository(Path ruta){
        this.ruta = ruta;
    }
    
    public void guardar(Alumno alumno) throws IOException{

        if(Files.exists(ruta) == false){

            try{

                Files.createDirectories(ruta.getParent());
                
                String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();

                try(BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.APPEND, StandardOpenOption.CREATE)){

                    writer.write(registro);
                    writer.newLine();


                }catch(IOException e){System.err.println("ERROR: " + e.getMessage());}

            }catch(IOException e){ System.err.println("ERROR: " +e.getMessage());}

        }else{
            String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();

            try(BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.APPEND, StandardOpenOption.CREATE)){

                writer.write(registro);
                writer.newLine();


            }catch(IOException e){
                System.err.println("ERROR: " + e.getMessage());
            }
        }

    }

    public ArrayList<Alumno> obtenerTodos() throws IOException{

        ArrayList<Alumno> obtenerTodos = new ArrayList<>();

        if(Files.exists(ruta) == false){

            System.out.println(obtenerTodos);
        
        }else{

            try(BufferedReader reader = Files.newBufferedReader(ruta)){

                String linea;

                while((linea = reader.readLine()) != null){
                    
                    String[] campos = linea.split(";");

                    String nombre = campos[0];
                    int edad = Integer.parseInt(campos[1]);
                    String ciclo = campos[2];

                    Alumno alumno = new Alumno(nombre, edad, ciclo);

                    obtenerTodos.add(alumno);
                }

            }catch(IOException e){System.err.println("ERROR: " + e.getMessage());}

        }

        return obtenerTodos;

    }

    public ArrayList<Alumno> buscarPorNombre(String nombre) throws IOException{

        ArrayList<Alumno> resultado = new ArrayList<>();        
        ArrayList<Alumno> alumnos = obtenerTodos();

        for(Alumno alumno : alumnos){

            boolean coincide = alumno.getNombre().toLowerCase().contains(nombre.toLowerCase());

            if(coincide == true){
                resultado.add(alumno);
            }

        }

        return resultado;

    }

    public boolean eliminarPorNombre(String nombre) throws IOException{

        ArrayList<Alumno> alumnos = obtenerTodos();
        boolean eliminado = false;
        
        for(int i = 0; i <= alumnos.size() -1 ; i++){

            Alumno alumno;
            alumno = alumnos.get(i);

            boolean encontrado = alumno.getNombre().equalsIgnoreCase(nombre);

            if(encontrado){

                alumnos.remove(i);
                eliminado = true;
                break;
            
            } 

        }

        if(eliminado == true){
            
            try(BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING)){
            
                for(Alumno alumno : alumnos){

                    String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();

                    writer.write(registro);
                    writer.newLine();
                }
            }   
        }
        
        return eliminado;

    }

    public void guardarTodos(ArrayList<Alumno> alumnos) throws IOException{

        for(Alumno alumno : alumnos ){guardar(alumno);}

    }

    public void sobreescribirTodos(ArrayList<Alumno> alumnos) throws IOException{

        try(BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)){

            for(Alumno alumno : alumnos){

                String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();

                writer.write(registro);
                writer.newLine();

            }

        }

    }
    




}
