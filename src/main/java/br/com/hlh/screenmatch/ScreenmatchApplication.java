package br.com.hlh.screenmatch;

import br.com.hlh.screenmatch.model.dadosEpisodio;
import br.com.hlh.screenmatch.model.dadosSerie;
import br.com.hlh.screenmatch.service.ConsumoAPI;
import br.com.hlh.screenmatch.service.converteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var consumoAPI = new ConsumoAPI();
		var json = consumoAPI.obterDados("https://www.omdbapi.com/?t=Dark&apikey=ed4ff614");
		System.out.println(json);
		converteDados conversor = new converteDados();
		dadosSerie dados = conversor.obterDados(json, dadosSerie.class);
		System.out.println(dados);
		json = consumoAPI.obterDados("https://www.omdbapi.com/?t=Dark&season=1&episode=1&apikey=ed4ff614");
		dadosEpisodio dadosEp = conversor.obterDados(json, dadosEpisodio.class);
		System.out.println(dadosEp);
	}
}
