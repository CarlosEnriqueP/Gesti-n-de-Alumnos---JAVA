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
    
}