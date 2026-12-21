package br.com.hlh.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record dadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao) {
}
