package models;

public class MainPromedio {
    public static void main(String[] args) {
        Promedio estudiante1 = new Promedio("Jorge Cubillo", "202501", 90.00f);
        Promedio estudiante2 = new Promedio("Stanlie Cordoba", "202502", 69.00f);

        System.out.println(estudiante1);
        System.out.println(estudiante2);
    }
}
