package com.hugo.omdb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.hugo.omdb.model.OmdbResponse;
import com.hugo.omdb.service.OmdbService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OmdbController {

    @Autowired
    private OmdbService omdbService;

    @GetMapping("/")
    public String index(
            @RequestParam(name = "tipo", required = false) String tipo,
            @RequestParam(name = "anio", required = false) String anio,
            Model model) {
        
        OmdbResponse.BusquedaResultado resultado = omdbService.buscarConFiltros(tipo, anio);

        if (resultado != null && resultado.getBusqueda() != null) {
            model.addAttribute("peliculas", resultado.getBusqueda());
            model.addAttribute("total", resultado.getTotalResultados());
        } else {
            model.addAttribute("peliculas", java.util.Collections.emptyList());
            model.addAttribute("total", "0");
        }

        model.addAttribute("tipoSeleccionado", tipo);
        model.addAttribute("anioSeleccionado", anio);

        return "index";
    }

    @GetMapping("/detalle")
    public String verDetalle(@RequestParam(name = "id") String id, Model model) {
        
        OmdbResponse.DetalleCompleto detalle = omdbService.buscarPorId(id);

        model.addAttribute("detalle", detalle);

        return "detalle";
    }
    

}
