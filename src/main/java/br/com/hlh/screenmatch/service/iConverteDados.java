package br.com.hlh.screenmatch.service;

public interface iConverteDados {
    <T> T obterDados(String json, Class <T> classe);
}
