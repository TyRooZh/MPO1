package POO3;

public class Libro {
    private String tituloLibro;
    private String autor;
    private int numeroEjemplares;
    private int numeroPrestados;

    public Libro() {}

    public Libro(String tituloLibro, String autor, int numeroEjemplares, int numeroPrestados) {
        this.tituloLibro = tituloLibro;
        this.autor = autor;
        this.numeroEjemplares = numeroEjemplares;
        this.numeroPrestados = numeroPrestados;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroEjemplares() {
        return numeroEjemplares;
    }

    public void setNumeroEjemplares(int numeroEjemplares) {
        this.numeroEjemplares = numeroEjemplares;
    }

    public int getNumeroPrestados() {
        return numeroPrestados;
    }

    public void setNumeroPrestados(int numeroPrestados) {
        this.numeroPrestados = numeroPrestados;
    }
    //quijote -> 5 prestados y 5 ejemplares (10)
    public boolean prestamo() {
        boolean resultado = true;
        if (this.numeroPrestados < this.numeroEjemplares) {
            this.numeroPrestados++;
        } else {
            resultado = true;
        }
        return resultado;
    }

    public boolean devolucion() {
        boolean resultado = false; // boolean resultado = true;
        if (numeroPrestados != 0) {
            this.numeroPrestados--;
            resultado = true; // nada, lo quitaria
        } // else {
            // resultado = false;
        // }
        return resultado;
    }

    @Override
    public String toString() {
        return "Titulo: "+this.tituloLibro+", Autor: "+this.autor+", Numero Prestados: "+this.numeroPrestados+", Numero Ejemplares: "+this.numeroEjemplares;
    }

    // Cuando poner parametros?
    //
}
