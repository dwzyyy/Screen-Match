package br.com.hlh.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.Date;

public record dadosEpisodio(@JsonAlias("Title") String titulo,
                            @JsonAlias("Episode") Integer numero,
                            @JsonAlias("imdbRating") String avaliacao,
                            @JsonAlias("Released") String dataDeLançamento) {
}
