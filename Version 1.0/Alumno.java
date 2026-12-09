public class Alumno {

    private String nombre;
    private int edad;
    private String ciclo;

    public Alumno(String nombre, int edad, String ciclo){

        if(nombre == null || (edad <= 0 || edad >= 80) || ciclo == null){
            
            System.out.println("introduce un valor correcto");
        }else{
            this.nombre = nombre;
            this.edad = edad;
            this.ciclo = ciclo;
        }

    }

    String getNombre(){return this.nombre;}
    int getEdad(){return this.edad;}
    String getCiclo(){return this.ciclo;}

    @Override
    public String toString() {
        
        return this.nombre + " - " + this.edad + " años" + " - " + this.ciclo;
    }
    
}
