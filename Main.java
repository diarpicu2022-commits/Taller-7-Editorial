import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String titulo;
        double precio;
        int anioPublicacion;
        int numeroPaginas;

        Scanner input = new Scanner(System.in);

        System.out.println("Bienvenido a la editorial ");

        //LIBRO
        System.out.println("vamos a crear un libro");

        System.out.println("Cual es el titulo del libro");
        titulo = input.nextLine();

        System.out.println("Cual es el precio del libro");
        precio = input.nextDouble();

        System.out.println("Cual es el año de publicacion");
        anioPublicacion = input.nextInt();

        System.out.println("Cual es el numero de paginas");
        numeroPaginas = input.nextInt();

        Libro miLibro = new Libro(titulo, precio, anioPublicacion, numeroPaginas);
        System.out.println(miLibro);

        // DISCO
        System.out.println("\nVamos a crear un DISCO");
 
        System.out.print("Duracion en minutos: ");
        float duracionMinutos = input.nextFloat();
        input.nextLine();
 
        System.out.print("Titulo del disco: ");
        String tituloDisco = input.nextLine();
 
        System.out.print("Precio del disco: ");
        double precioDisco = input.nextDouble();
        input.nextLine();
 
        Disco miDisco = new Disco(duracionMinutos, tituloDisco, precioDisco);

        //VIDEO
        System.out.println("\nVamos a crear un VIDEO");
 
        System.out.println("Seleccione el idioma:");
        System.out.println("  1. ESPAÑOL");
        System.out.println("  2. INGLES");
        System.out.println("  3. PORTUGUES");
        System.out.print("Opcion: ");
        int opcion = input.nextInt();
 
        Idioma idioma;
        switch (opcion) {
            case 2:  idioma = Idioma.INGLES;     break;
            case 3:  idioma = Idioma.PORTUGUES;  break;
            default: idioma = Idioma.ESPAÑOL;    break;
        }
 
        System.out.print("Duracion en horas: ");
        float duracionHoras = input.nextFloat();
        input.nextLine();
 
        System.out.print("Titulo del video: ");
        String tituloVideo = input.nextLine();
 
        System.out.print("Precio del video: ");
        double precioVideo = input.nextDouble();
 
        Video miVideo = new Video(idioma, duracionHoras, tituloVideo, precioVideo);
 
        //RESULTADOS
        System.out.println("\n=== Resultados ===");
        System.out.println(miLibro);
        System.out.println(miDisco);
        System.out.println(miVideo);
 
        input.close();
    }
    }

