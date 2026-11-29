package com.alex.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Catalogo implements Serializable {
    private List<Pelicula> peliculas;

    public Catalogo(List <Pelicula> peliculas) {
        this.peliculas = peliculas;
    }
    public Catalogo(){
        this.peliculas=new ArrayList<>();
    }

    public List <Pelicula> getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(List <Pelicula> peliculas) {
        this.peliculas = peliculas;
    }
}
