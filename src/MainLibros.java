import models.Libro;

public class MainLibros {
    public static void main(String[] args) {
        Libro libro = new Libro("Cien años de soledad", "Gabriel García Márquez", 471);
        System.out.println(libro.Descripcion());
    }
}

