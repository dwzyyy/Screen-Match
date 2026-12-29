package br.com.hlh.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import java.util.List;

public record dadosTemporada(@JsonAlias("Season") Integer temporada,
                             @JsonAlias("Episodes") List<dadosEpisodio> episodios) {
}