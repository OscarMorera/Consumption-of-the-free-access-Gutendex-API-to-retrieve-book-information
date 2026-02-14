package com.aluracursos.desafio.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import com.aluracursos.desafio.model.Datos;


import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)

public record Datos (
     @JsonAlias ("results") List<DatosLibros> resultados

) {

}
