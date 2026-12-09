import java.io.IOException;
import java.util.ArrayList;

public class AlumnoService {

    private AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository){this.repository = repository;}

    void registrarAlumno(String nombre, int edad,String ciclo) throws IOException{

        Alumno alumno = new Alumno(nombre,edad,ciclo);

        repository.guardar(alumno);

    }

    ArrayList<Alumno> listarAlumnos() throws IOException{

        repository.obtenerTodos();
        return repository.obtenerTodos();
    }

    ArrayList<Alumno> buscarPorAlumnos(String nombre) throws IOException{

        ArrayList<Alumno> alumnos = repository.buscarPorNombre(nombre);
        return alumnos;

    }

    boolean eliminarAlumno(String nombre) throws IOException{

        boolean eliminar = repository.eliminarPorNombre(nombre);
        return eliminar;
    }
    
}
