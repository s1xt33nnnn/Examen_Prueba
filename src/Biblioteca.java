public class Biblioteca {
    private Libro[] librosDisp;
    private int numLibros;

    public Biblioteca(int cantidadLibros) {
        librosDisp = new Libro[cantidadLibros];
    }

    public boolean anadirLibro(Libro libro1) {
        if (numLibros >= librosDisp.length) {
            return false;
        }else {
            librosDisp[numLibros] = libro1;
            numLibros++;
            return true;
        }
    }

    public Libro[] buscarPorAutor(String autor) {
        int contador = 0;
        for (int i = 0; i < numLibros; i++) {
            if (librosDisp[i].getAutor().equals(autor)) {
                contador++;
            }
        }
        Libro[] librosAutores = new Libro[contador];
        contador = 0;
        for (int i = 0; i < numLibros; i++) {
            if (librosDisp[i].getAutor().equals(autor)) {
                librosAutores[contador] = librosDisp[i];
                contador++;
            }
        }
        return librosAutores;
    }

    public boolean prestar(String titulo) {

        for (int i = 0; i < numLibros; i++) {
            if (librosDisp[i].getTitulo().equals(titulo)) {
                if (librosDisp[i].isDisponible()) {
                    librosDisp[i].setDisponible(false);
                    return true;
                }
            }
        }
        return false;
    }

    public void devolver(String titulo) {
        for (int i = 0; i < numLibros; i++) {
            if (librosDisp[i].getTitulo().equals(titulo)) {
                librosDisp[i].setDisponible(true);
                return;
            }
        }
    }

    @Override
    public String toString() {
        String s = "";
        int contador = 0;
        int contadorDispo = 0;
        for (int i = 0; i < numLibros; i++) {
            contador++;
            s += contador+ "" + librosDisp[i] + "\n";
        }
        for (int i = 0; i < numLibros; i++) {
            if (librosDisp[i].isDisponible()){
                contadorDispo++;
            }
        }
        return s + "Total disponibles: " + contadorDispo;
    }
}
