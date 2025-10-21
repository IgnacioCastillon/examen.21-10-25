import service.ServicioFiltradoPeliculas;

public class Main {
    static void main() {
        ServicioFiltradoPeliculas peliculas = new ServicioFiltradoPeliculas(); //Se crea un nuevo servicio
        peliculas.filtrarPorAño(1975, true);
        peliculas.filtrarPorAño(1985, false); //Se prueban funciones
        peliculas.filtrarPorTitulo("El ");
    }
}
