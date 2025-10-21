package data;

import models.Pelicula;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CSVDataReader {

    public ArrayList<Pelicula> findAllPeliculas() {
        ArrayList<Pelicula> listaPeliculas = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("Peliculas.csv"));
            String linea;
            while ((linea = br.readLine())!= null){ //A linea se le da el valor de la siguiente linea del archivo si no es nullo
                Pelicula p = new Pelicula(); //Se crea un objeto pelicula
                String[] partes = linea.split(","); //Se divide la linea por ,
                p.setId(Integer.parseInt(partes[0])); //Se añaden los datos
                p.setTitulo(partes[1]);
                p.setAño(Integer.parseInt(partes[2]));
                p.setDirector(partes[3]);
                p.setGenero(partes[4]);

                listaPeliculas.add(p); //Se añade al arraylist

            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return listaPeliculas; //Se devuelve la lista
    }
}
