public class Movies{
    public static void main(String [] args) {
        
        Pelicula peli = new Pelicula();

        peli.nombrepelicula = "Anabelle";
        peli.generopelicula = "Terror";
        peli.anosalidapelicula = 2012;
        peli.directorpelicula = "Guillermo del Toro";
        peli.duracionpelicula = "2h 30min";

        peli.mostrarInfo();

        System.out.println("----------------------");

        Pelicula peli2 = new Pelicula();
        
        peli2.nombrepelicula = "Son como niños";
        peli2.generopelicula = "Comedia";
        peli2.anosalidapelicula = 2016;
        peli2.directorpelicula = "Adam Sandler";
        peli2.duracionpelicula = "2h 20min";

        peli2.mostrarInfo();

        System.out.println("----------------------");

        Pelicula peli3 = new Pelicula();
        
        peli3.nombrepelicula = "John Wick";
        peli3.generopelicula = "Acción";
        peli3.anosalidapelicula = 2006;
        peli3.directorpelicula = "Keanu Reeves";
        peli3.duracionpelicula = "3h 35min";

        peli3.mostrarInfo();
    }
}