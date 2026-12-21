package br.com.hlh.screenmatch.service;

import br.com.hlh.screenmatch.model.dadosSerie;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class converteDados implements iConverteDados {

    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (JacksonException e) {
            throw new RuntimeException(e);
        }
    }
}