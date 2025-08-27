package models;
import java.util.Scanner;

public class MainEstudiante {
    public static void main(String[] args) {
        System.out.println("Universidad Americana");

        int edad = 18;
        System.out.println("Mi edad es: " + edad);

        float promedio = 90;
        System.out.println("Mi promedio es: " + promedio);

        Scanner input = new Scanner(System.in);
        String nombre;
        System.out.print("Ingresar el nombre: ");
        nombre = input.nextLine();

        // Asumiendo que tienes una clase Estudiante con sus setters
        Estudiante jorge = new Estudiante();
        jorge.setNombre("Jorge");
        jorge.setApellido("Cubillo");
        jorge.setCarrera("Ingeniería en Sistemas");
        jorge.setNotas(100.00f);

        System.out.println("El estudiante es " + jorge.getNombre() + " " + jorge.getApellido());

        input.close(); // buena práctica
    }
}
