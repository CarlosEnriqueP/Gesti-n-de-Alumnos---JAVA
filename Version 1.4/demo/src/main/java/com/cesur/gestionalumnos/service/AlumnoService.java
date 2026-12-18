package com.cesur.gestionalumnos.service;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.nio.file.Path;

public class AlumnoService {

    private AlumnoRepository repository;
    private AlumnoJsonRepository jsonRepository;

    public AlumnoService(){}
    
    public AlumnoService(AlumnoRepository repository, AlumnoJsonRepository jsonRepository){
        
        this.repository = repository;
        this.jsonRepository = jsonRepository;
    
    }

    public void registrarAlumno(String nombre, int edad,String ciclo) throws IOException{

        Alumno alumno = new Alumno(nombre,edad,ciclo);

        repository.guardar(alumno);

    }

    public ArrayList<Alumno> listarAlumnos() throws IOException{

        repository.obtenerTodos();
        return repository.obtenerTodos();
    }

    public ArrayList<Alumno> buscarPorAlumnos(String nombre) throws IOException{

        ArrayList<Alumno> alumnos = repository.buscarPorNombre(nombre);
        return alumnos;

    }

    public boolean eliminarAlumno(String nombre) throws IOException{

        boolean eliminar = repository.eliminarPorNombre(nombre);
        return eliminar;
    }

    public void exportarAlumnos(Path ruta) throws IOException{

        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        jsonRepository.escribir(ruta,alumnos);

    }

    public void importarAlumnos(Path ruta) throws IOException{

        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);

        repository.guardarTodos(alumnos);

    }

    public void importarYReemplazar(Path ruta) throws IOException{

        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);

        repository.sobreescribirTodos(alumnos);


    }

    public ArrayList<Alumno> buscarAlumnosPorCiclo(String ciclo) throws IOException {

        // Recuperamos todos los alumnos del archivo TXT
        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        // Creamos una lista para guardar los encontrados
        ArrayList<Alumno> encontrados = new ArrayList<>();

        // Recorremos todos los alumnos
        for (Alumno alumno : alumnos) {

            // Comparamos los ciclos ignorando mayúsculas y minúsculas
            if (alumno.getCiclo().equalsIgnoreCase(ciclo)) {

                // Si coinciden, añadimos el alumno a la lista
                encontrados.add(alumno);
            }
        }

        // Devolvemos los alumnos encontrados
        return encontrados;
    }

    public boolean modificarAlumno(String nombre, String nuevoNombre, int nuevaEdad, String nuevoCiclo) throws IOException {

        // Recuperamos todos los alumnos
        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        // Recorremos la lista
        for (Alumno alumno : alumnos) {

            // Buscamos el nombre ignorando mayúsculas
            if (alumno.getNombre().equalsIgnoreCase(nombre)) {

                // Modificamos los datos
                alumno.setNombre(nuevoNombre);
                alumno.setEdad(nuevaEdad);
                alumno.setCiclo(nuevoCiclo);

                // Guardamos la lista actualizada
                repository.sobreescribirTodos(alumnos);

                // Indicamos que se ha modificado
                return true;
            }
        }

        // Si llegamos aquí, no se encontró el alumno
        return false;
    }
    
    public boolean exportarAlumnosPorCiclo(String ciclo, Path ruta) throws IOException {

        // Buscamos los alumnos del ciclo indicado
        ArrayList<Alumno> alumnos = buscarAlumnosPorCiclo(ciclo);

        // Si no hay alumnos, no creamos el archivo
        if (alumnos.isEmpty()) {
            return false;
        }

        // Exportamos los alumnos encontrados a JSON
        jsonRepository.escribir(ruta, alumnos);

        return true;
    }

    public void mostrarEstadistica()throws IOException{

        int totalAlumnos = 0;
        int sumaEdades = 0;
        int mayorEdad = 0;
        int menorEdad = 100;
        int indice = 0;
        int iMayor = 0;
        int iMenor = 0;
        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        for(Alumno alumno : alumnos){

            int edad = alumno.getEdad();

            totalAlumnos++;
            sumaEdades += edad;

            if (edad > mayorEdad) {
                
                mayorEdad = edad;
                iMayor = indice;
                
            }

            if (edad < menorEdad) {
                
                menorEdad = edad;
                iMenor = indice;

            }

            indice++;
        }   

        float mediaEdad = sumaEdades / totalAlumnos;

        System.out.println("Total alumnos: " + totalAlumnos);
        System.out.println("Edad media: " + mediaEdad);
        System.out.println("Mayor edad: " + alumnos.get(iMayor));
        System.out.println("Menor edad: " + alumnos.get(iMenor));

    }
   
}