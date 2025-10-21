package service;

import data.CSVDataReader;
import models.Pelicula;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ServicioFiltradoPeliculas {

    CSVDataReader csv = new CSVDataReader();
    ArrayList<Pelicula> listaPeliculas = csv.findAllPeliculas();

    public void filtrarPorAño(Integer año, boolean posterior) {
        String titulo = "";
        if (posterior) {
            titulo = "posterior"+año+".csv";
        }else{
            titulo = "anterior"+año+".csv";
        }

        //Se crea el titulo basandose en el nombre y en el estado del boolean posterior

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(titulo))) {

            for (Pelicula p : listaPeliculas) {
                int añoPelicula = p.getAño();


                if ((posterior && añoPelicula >= año) || (!posterior && añoPelicula < año)) { //Se comprueba si las condiciones se cumplen
                    bw.write(p.getId() + "," + p.getTitulo() + "," + p.getAño() + "," + p.getDirector() + "," + p.getGenero()); // Si se cumple se escribe en el archivo
                    bw.newLine(); //Se pasa de linea
                }
            }

            System.out.println("Películas filtradas con éxito. Resultados en: " + titulo);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void filtrarPorTitulo(String cadena) {
        String nombreArchivo = cadena+".csv"; //Se crea el titulo con el String de busqueda

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (Pelicula p : listaPeliculas) { //Se comprueba pelicula por pelicula
                if (p.getTitulo().toLowerCase().contains(cadena.toLowerCase())) { //Si el titulo de la pelicula en minuscula contiene el String buscado
                    bw.write(p.getId() + "," + p.getTitulo() + "," + p.getAño() + "," + p.getDirector() + "," + p.getGenero()); // Se escribre
                    bw.newLine();//Se pasa de linea
                }
            }

            System.out.println("Películas filtradas con éxito. Resultados en: " + nombreArchivo);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}