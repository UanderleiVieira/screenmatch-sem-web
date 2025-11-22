package br.com.alura.screenmatch.service;

public interface IConverteDados {
    <T> T buscaDados(String json, Class<T> classe);
}
