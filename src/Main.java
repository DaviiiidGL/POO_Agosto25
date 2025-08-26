import biblioteca.Autor;
import biblioteca.Libro;
import biblioteca.LibroxUsuario;
import biblioteca.Usuario;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Autor> autores = new ArrayList();
        Autor autor = new Autor("Valentina",
                "Chichombia");
        Libro libro = new Libro(1,"No es un mes contigo",
                "No es nada romántico",2025,
                false,autor);
        Libro libro2 = new Libro(2,"No perder POO",
                "Tortura psicológica",2025,
                true,autor);

        Autor samuel=new Autor("Cristina la Malvada"
                ,"España");
        Autor sebas=new Autor("Cristal",
                "Belice");
        Libro librito=new Libro(3,"Mi vida en las calles de Barcelona",
                "Biografía",2028,true,samuel);
        Libro memorias=new Libro(4,"Memorias de una ....",
                "Aventura",2024,true,sebas);
        autores.add(samuel);
        autores.add(sebas);
        autores.add(autor);
        ArrayList<Libro> libros = new ArrayList();
        libros.add(librito);
        libros.add(memorias);
        libros.add(libro);
        libros.add(libro2);
        System.out.println(libro2.isDisponible());
        Usuario jp=new Usuario(1,"Juan Pablo",
                "xxx@xxx.com","32554");
        LibroxUsuario w=new LibroxUsuario(
                1,"25/08/25",libro2,jp
        );
        System.out.println(libro2.isDisponible());

        //Muestre los libros disponibles
        System.out.println("******************");
        System.out.println("Libros disponibles:");
        for(int i=0; i<libros.size();i++) {
            if(libros.get(i).isDisponible()) {
                System.out.println(libros.get(i).getTitulo());
            }
        }

        //Muestre los autores y sus libros
        System.out.println("***********");
        for(int i=0; i<autores.size();i++) {
            System.out.println(autores.get(i).getNombre()+":");
            for(int j=0; j<autores.get(i).getLibros().size();j++) {
                System.out.println(autores.get(i).getLibros().get(j).getTitulo());
            }
        }
        //Pueden prestar libros
        //Mostrar el historial de los prestamos de los libros
        //Mostrar los prestamos realizados por JP
        System.out.println("**********");
        for(int i=0; i<jp.prestamos.size();i++) {
            System.out.println(libros.get(i).getTitulo());
        }

    }
}