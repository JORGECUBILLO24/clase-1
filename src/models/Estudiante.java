package models;

public class Estudiante {
    private String nombre;
    private String apellido;
    private String carrera;
    private float notas;

    public Estudiante(String nombre, String carrera, float notas, String apellido) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.notas = notas;
        this.apellido = apellido;
    }

    public Estudiante() {
        // Constructor vacío para poder crear objetos sin parámetros
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public float getNotas() {
        return notas;
    }

    public void setNotas(float notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", carrera='" + carrera + '\'' +
                ", notas=" + notas +
                '}';
    }
}
