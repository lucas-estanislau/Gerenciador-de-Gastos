package entities;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GerenciadorDeGastos {
    private Map<String, Double> gastos = new HashMap<>();

    public GerenciadorDeGastos() {}

    public void adicionarGasto(String descricao, Double valor) {
        gastos.put(descricao, valor);
    }

    public void inserirGastos() {
        Scanner sc = new Scanner(System.in);
        String descricao;
        Double valor = 0.0;

        while(true) {
            System.out.print("Descreva o gasto: ");
            descricao = sc.nextLine();
            if(descricao.equals("0")) {
                break;
            }
            System.out.print("Digite o valor do gasto: ");
            valor = sc.nextDouble();
            if(valor.intValue() == 0) {
                break;
            }

            sc.nextLine();

            adicionarGasto(descricao, valor);
            System.out.println();
        }

        imprimirGastos(this.gastos);
    }

    public void imprimirGastos(Map<String, Double> gastos) {
        gastos.forEach((descricao, valor) ->
                System.out.println(descricao + ": R$ " + valor)
        );
    }
}
