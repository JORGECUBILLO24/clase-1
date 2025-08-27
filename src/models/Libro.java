package models;

public class Libro {
    private String titular;
    private String autor;
    private int numPaginas;
    public Libro(String titular, String autor, int numPaginas) {
        this.titular = titular;
        this.autor = autor;
        this.numPaginas = numPaginas;
    }
    public String Descripcion(){
        return "Titular: " + titular + ", autor: " + autor + ", numPaginas: " + numPaginas;

    }
}
