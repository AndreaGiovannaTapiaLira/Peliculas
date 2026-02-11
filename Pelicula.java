public class Pelicula {
    String nombrepelicula = "Generico";
    String generopelicula = "Generico";
    int anosalidapelicula = 0;
    String directorpelicula = "Generico";
    String duracionpelicula = "Generico";

    public void mostrarInfo() {
        System.out.println("El Nombre de la pélicula es: " + nombrepelicula);
        System.out.println("El Género de la pélicula es de: " + generopelicula);
        System.out.println("El Año de salida de la pélicula es: " + anosalidapelicula);
        System.out.println("El Director de la pélicula es: " + directorpelicula);
        System.out.println("La Duración de la pélicula es de: " + duracionpelicula);
    }
}