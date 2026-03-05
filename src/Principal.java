public class Principal {

    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();
        EntradaDados entrada = new EntradaDados();

        int opcao = 1;

        while (opcao != 0) {

            entrada.mostrarMenu();
            opcao = entrada.lerOpcao();

            if (opcao == 0) {
                System.out.println("Encerrando calculadora...");
                break;
            }

            double valorUm = entrada.lerNumero();
            double valorDois = entrada.lerNumero();

            double resultado = 0;

            switch (opcao) {

                case 1:
                    resultado = calculadora.somar(valorUm, valorDois);
                    break;

                case 2:
                    resultado = calculadora.subtrair(valorUm, valorDois);
                    break;

                case 3:
                    resultado = calculadora.multiplicar(valorUm, valorDois);
                    break;

                case 4:
                    resultado = calculadora.dividir(valorUm, valorDois);
                    break;

                default:
                    System.out.println("Opção inválida!");
                    continue;
            }

            System.out.println("Resultado: " + resultado);
        }

        System.out.println("Programa finalizado.");
    }
}