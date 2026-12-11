public class Libro {
    private String titulo;
    private String autor;
    private int año;
    private boolean disponible;

    public Libro(String titulo, String autor, int año, boolean disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.disponible = disponible;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAño() {
        return año;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String s;
        if (disponible){
            s = "disponible";
        }else {
            s = "prestado";
        }
        return titulo + " ( "+ autor + ", " + año + ") - " + s ;
    }
}
