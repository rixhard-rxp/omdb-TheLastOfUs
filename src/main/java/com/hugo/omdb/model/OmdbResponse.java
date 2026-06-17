package com.hugo.omdb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

public class OmdbResponse {
    
    @Data
    public static class BusquedaResultado {

        @JsonProperty("Search")
        private List<PeliculaBasica> busqueda;

        @JsonProperty("totalResults")
        private String totalResultados;

        @JsonProperty("Response")
        private String respuesta;
    }

    @Data
    public static class PeliculaBasica {
        @JsonProperty("Title")
        private String titulo;
        
        @JsonProperty("Year")
        private String anio;
        
        @JsonProperty("imdbID")
        private String imdbId;
        
        @JsonProperty("Type")
        private String tipo;
        
        @JsonProperty("Poster")
        private String poster;
    }

    @Data
    public static class DetalleCompleto {
        @JsonProperty("Title")
        private String titulo;
        
        @JsonProperty("Year")
        private String anio;
        
        @JsonProperty("Released")
        private String estreno;
        
        @JsonProperty("Runtime")
        private String duracion;
        
        @JsonProperty("Genre")
        private String genero;
        
        @JsonProperty("Director")
        private String director;
        
        @JsonProperty("Actors")
        private String actores;
        
        @JsonProperty("Plot")
        private String trama;
        
        @JsonProperty("Poster")
        private String poster;
        
        @JsonProperty("imdbRating")
        private String calificacion;
    }
}
