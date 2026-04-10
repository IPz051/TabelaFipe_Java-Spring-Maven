package br.com.alura.TabelaFipe.Service;

import java.util.List;

public interface IConverteDados {

    <T> T obterDados(String json, Class<T> classe); // Retorna um objeto
    <T> List<T> obterLista(String json, Class<T> classe); // Retorna uma lista de objetos
}
