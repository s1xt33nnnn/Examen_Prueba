public class Socio {
    private String nombre;
    private Libro[] librosPrestados;
    private int numLibros;

    public Socio(String nombre) {
        this.nombre = nombre;
        this.librosPrestados = new Libro[3];
        for (int i = 0; i < librosPrestados.length; i++) {
            librosPrestados[i] = null;
        }
        numLibros = 0;
    }

    /**public boolean pedirLibro (Biblioteca biblioteca, String titulo){
        if (numLibros >= 3){
            return false;
        }else {
            biblioteca.prestar(titulo);
        }

    }**/
}
