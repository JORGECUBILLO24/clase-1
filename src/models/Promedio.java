package models;

public class Promedio {
    private String nombre;
    private String matricula;
    private float promedio;

    // Constructor
    public Promedio(String nombre, String matricula, float promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public float getPromedio() {
        return promedio;
    }

    public void setPromedio(float promedio) {
        this.promedio = promedio;
    }

    // Método para verificar si aprobó
    public boolean aprobo() {
        return promedio >= 70;
    }

    @Override
    public String toString() {
        return "Promedio{" +
                "nombre='" + nombre + '\'' +
                ", matricula='" + matricula + '\'' +
                ", promedio=" + promedio +
                ", estado=" + (aprobo() ? "Aprobado" : "Reprobado") +
                '}';
    }
}
