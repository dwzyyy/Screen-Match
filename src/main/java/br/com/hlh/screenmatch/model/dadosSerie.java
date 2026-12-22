package br.com.hlh.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Coloquei esse @JsonIgnoreProperties como true, mas nem precisava. O código roda sem ele e conitnua apresentando apenas o que colocamos aqui para aparecer.
//@JsonIgnoreProperties(ignoreUnknown = true)
public record dadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao) {
}
