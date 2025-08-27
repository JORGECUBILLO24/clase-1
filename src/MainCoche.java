import models.Coche;

public class MainCoche {
    public static void main(String[] args) {
        Coche coche = new Coche("Toyota", "Hilux", 2020);
        System.out.println(coche.showInfo());
    }
}
