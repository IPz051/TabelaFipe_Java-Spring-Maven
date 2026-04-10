package br.com.alura.TabelaFipe.Principal;

import br.com.alura.TabelaFipe.Model.Dados;
import br.com.alura.TabelaFipe.Model.Modelos;
import br.com.alura.TabelaFipe.Model.Veiculo;
import br.com.alura.TabelaFipe.Service.ConsumoApi;
import br.com.alura.TabelaFipe.Service.ConverteDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;



public class principal {

    private final Scanner leitura = new Scanner(System.in);
    private final ConsumoApi consumoApi = new ConsumoApi();
    private final ConverteDados converteDados = new ConverteDados();
    private static final String URL_BASE = "https://parallelum.com.br/fipe/api/v1";

    public void exibeMenu() {
        while (true) {
            String menu = """
                    -- Menu --
                    1 - Carro
                    2 - Moto
                    3 - Caminhão
                    4 - Sair

                    Digite a opção desejada:
                    """;

            System.out.println(menu);
            String opcao = leitura.nextLine().trim();

            String tipoVeiculo = switch (opcao) {
                case "1" -> "carros";
                case "2" -> "motos";
                case "3" -> "caminhoes";
                case "4" -> null;
                default -> "";
            };

            if (tipoVeiculo == null) {
                System.out.println("Saindo do programa");
                break;
            }

            if (tipoVeiculo.isEmpty()) {
                System.out.println("Opção inválida");
                continue;
            }

            String endereco = URL_BASE + "/" + tipoVeiculo + "/marcas";
            String json = consumoApi.obterDados(endereco);
            System.out.println(json);

            var marcas = converteDados.obterLista(json, Dados.class);
            marcas.stream()
                    .sorted(Comparator.comparing(Dados::nome))
                    .forEach(System.out::println);
            System.out.println("Informe o código da marca desejada:");
            var codigoMarca = leitura.nextLine().trim();

            var modelos = consumoApi.obterDados(endereco + "/" + codigoMarca + "/modelos");
            var modeloLista = converteDados.obterDados(modelos, Modelos.class);
            System.out.println("\n Modelos:");
            modeloLista.modelos().stream()
                    .sorted(Comparator.comparing(Dados::nome))
                    .forEach(System.out::println);

            System.out.println("\n Informe o código do modelo desejado:");
            var nomeVeiculo = leitura.nextLine().trim();

            List<Dados> modelosFiltrados = modeloLista.modelos().stream()
                    .filter(modelo -> modelo.nome().toLowerCase().contains(nomeVeiculo.toLowerCase()))
                    .collect(Collectors.toList());
                
                System.out.println("\n Informe o código do modelo desejado:");
                var codigoModelo = leitura.nextLine().trim();

                endereco = URL_BASE + "/" + tipoVeiculo + "/marcas/" + codigoMarca + "/modelos/" + codigoModelo + "/anos";
                json = consumoApi.obterDados(endereco);
                List<Dados> anos = converteDados.obterLista(json, Dados.class);
                anos.stream()
                        .sorted(Comparator.comparing(Dados::nome))
                        .forEach(System.out::println);
                List<Veiculo> veiculos = new ArrayList<>();
                for(int i = 0; i < anos.size(); i++){
                   var enderecoAnos = endereco + "/" + anos.get(i).codigo();
                   json = consumoApi.obterDados(enderecoAnos);
                   Veiculo veiculo = converteDados.obterDados(json, Veiculo.class);
                   veiculos.add(veiculo);
                }

                System.out.println("\n Todos os veiculos filtrados por avaliação do ano:");
                veiculos.stream()
                        .sorted(Comparator.comparing(Veiculo::anoModelo))
                        .forEach(System.out::println);


                
                
                

        }
    }
}
