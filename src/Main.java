
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Olá, seja bem-vindo ao Conversor de Dinheiro! >.<");

        while (true) {

            int escolha = 0;

            while (escolha < 1 || escolha > 5) {

                System.out.println("\nDigite o número da moeda a ser convertida:");
                System.out.println("#1 - Real");
                System.out.println("#2 - Dólar");
                System.out.println("#3 - Iene");
                System.out.println("#4 - Yuan");
                System.out.println("#5 - Parar o programa");

                try {

                    escolha = scan.nextInt();

                    if (escolha == 5) {

                        System.out.println();
                        System.out.println("Encerrando o programa...");
                        return;

                    }

                } catch (InputMismatchException e) {

                    System.out.println();
                    System.out.println("Por favor, digite um número válido.");
                    scan.nextLine(); // limpa entrada inválida

                }
            }

            int escolha1 = 0;

            while (escolha1 < 1 || escolha1 > 5 || escolha1 == escolha) {

                System.out.println("\nAgora escolha a moeda de destino:");
                System.out.println("#1 - Real");
                System.out.println("#2 - Dólar");
                System.out.println("#3 - Iene");
                System.out.println("#4 - Yuan");
                System.out.println("#5 - Parar o programa");

                try {

                    escolha1 = scan.nextInt();

                    if (escolha1 == 5) {
                        System.out.println();
                        System.out.println("Encerrando o programa...");
                        return;
                    }

                    if (escolha1 == escolha) {
                        System.out.println();
                        System.out.println("As moedas devem ser diferentes!");
                    }

                } catch (InputMismatchException e) {

                    System.out.println();
                    System.out.println("Por favor, digite um número válido.");
                    scan.nextLine();

                }
            }

            float quantidade = 0;

            while (quantidade <= 0) {
                System.out.println("\nDigite a quantidade a ser convertida:");

                try {

                    quantidade = scan.nextFloat();

                    if (quantidade <= 0) {
                        System.out.println("Digite um número maior que zero.");
                    }

                } catch (InputMismatchException e) {

                    System.out.println("Por favor, digite um número válido.");
                    scan.nextLine();

                }
            }

            String[] codigosMoeda = {"BRL", "USD", "JPY", "CNY"};
            String moedaOrigem = codigosMoeda[escolha - 1];
            String moedaDestino = codigosMoeda[escolha1 - 1];

            // Consulta a API
            ConsultaApi consultaApi = new ConsultaApi();
            consultaApi.consultarApi(moedaOrigem, moedaDestino, quantidade);

            System.out.println("\nDeseja fazer outra conversão? (1 = Sim, 2 = Não)");
            int continuar = 0;

            try {

                continuar = scan.nextInt();

            } catch (InputMismatchException e) {

                System.out.println("Entrada inválida. Encerrando o programa.");
                return;

            }

            if (continuar != 1) {

                System.out.println("Até a próxima!");
                return;

            }
        }
    }
}
