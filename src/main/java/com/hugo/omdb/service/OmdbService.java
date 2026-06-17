package com.hugo.omdb.service;

import com.hugo.omdb.model.OmdbResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OmdbService {

    private final String API_KEY = System.getenv("API_KEY") != null ? System.getenv("API_KEY") : "20cae849";

    private final String BASE_URL = "https://www.omdbapi.com/";

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * 
     * @param tipo filtro para añadir a la URL 
     * @param anio filtro para añadir a la URL
     * @return Petición detallada con los parametros que haya escogido el usuaruo
     */
    public OmdbResponse.BusquedaResultado buscarConFiltros(String tipo, String anio) {
        // Inici la URL base con la palabra clave (The Last Of Us) y la API key
        StringBuilder urlBuilder = new StringBuilder(BASE_URL);
                                   urlBuilder.append("?apikey=").append(API_KEY);
                                   urlBuilder.append("&s=The+Last+of+Us");

        // Si el usuario seleccionó un tipo específico se añada a la URL
        if (tipo != null && !tipo.isEmpty()) {
            urlBuilder.append("&type=").append(tipo);
        }

        // Si el usuario selecciona un año se añade a la URL
        if (anio != null && !anio.isEmpty()) {
            urlBuilder.append("&y=").append(anio);
        }

        String urlFinal = urlBuilder.toString();
        System.out.println("URL Solicitada: " + urlFinal);

        // Se dispara la petición a la API externa y se mapea la lista resultante
        return restTemplate.getForObject(urlFinal, OmdbResponse.BusquedaResultado.class);
    }

    /**
     * Busca el detalle completo de un contenido
     * 
     * @param imdbId parametro para buscar los detalles de un contenido
     * @return Disparamos la petición usando el parámetro 'i' para traer el objeto detallado
     */
    public OmdbResponse.DetalleCompleto buscarPorId(String imdbId) {
        String urlFinal = BASE_URL + "?i=" + imdbId + "&apikey=" + API_KEY;

        return restTemplate.getForObject(urlFinal, OmdbResponse.DetalleCompleto.class);
    }
}
