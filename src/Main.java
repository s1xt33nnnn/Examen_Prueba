public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca(5);
        Libro l1 = new Libro("Libro de conocimientos","Victor Alonso",2007,true);
        Libro l2 = new Libro("Segundo libro","Victor Alonso",2009,false);
        Libro l3 = new Libro("Libro de conocimientos 3","Victor Alonso",20012,true);
        Libro l4 = new Libro("Libro de conocimientos 4","Victor Alonso",20015,true);
        b.anadirLibro(l1);
        b.anadirLibro(l2);
        b.anadirLibro(l3);
        b.anadirLibro(l4);
        System.out.println(b);
    }
}
