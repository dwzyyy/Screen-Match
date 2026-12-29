package br.com.hlh.screenmatch.principal;

import br.com.hlh.screenmatch.model.dadosEpisodio;
import br.com.hlh.screenmatch.model.dadosSerie;
import br.com.hlh.screenmatch.model.dadosTemporada;
import br.com.hlh.screenmatch.service.ConsumoAPI;
import br.com.hlh.screenmatch.service.converteDados;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();
    converteDados conversor = new converteDados();

    private final String ENDERECO = "https://www.omdbapi.com/?t=";
    private final String APY_KEY = "&apikey=c7fa143b";

    public void exibeMenu(){
        System.out.println("Digite o nome da séria para buscar: ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + APY_KEY);
        dadosSerie dados = conversor.obterDados(json, dadosSerie.class);
        System.out.println(dados);

        List<dadosTemporada> temporadas = new ArrayList<>();
		for (int i = 1; i<=dados.totalTemporadas(); i++) {
			json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + APY_KEY);
			dadosTemporada dadosTemp = conversor.obterDados(json, dadosTemporada.class);
			temporadas.add(dadosTemp);
		}
		temporadas.forEach(System.out::println);

        for(int i = 0; i < dados.totalTemporadas(); i++) {
            List<dadosEpisodio> episodioTemporadas = temporadas.get(i).episodios();
            for(int j = 0; j < episodioTemporadas.size(); j++){
                System.out.println(episodioTemporadas.get(j).titulo());
            }
        }
        temporadas.forEach(t -> t.episodios().forEach(e -> System.out.println(e.titulo())));
    }
}