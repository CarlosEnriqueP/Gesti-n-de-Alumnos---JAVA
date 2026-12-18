package com.cesur.gestionalumnos.model;

public class Alumno {

    private String nombre;
    private int edad;
    private String ciclo;

    public Alumno(){}

    public Alumno(String nombre,int edad,String ciclo){

        this.nombre = nombre;
        this.edad = edad;
        this.ciclo = ciclo;
    }

    public String getNombre(){return this.nombre;}
    public int getEdad(){return this.edad;}
    public String getCiclo(){return this.ciclo;}

    public void setNombre(String nombre){this.nombre = nombre;}
    public void setEdad(int edad){this.edad = edad;}
    public void setCiclo(String ciclo){this.ciclo = ciclo;}

    @Override
    public String toString() {
        
        return this.nombre + " - " + this.edad + " años" + " - " + this.ciclo;
    }
}
