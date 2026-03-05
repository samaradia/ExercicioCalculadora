import java.util.Scanner;

public class EntradaDados {
    Scanner leitura = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n========CALCULADORA========");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtrair");
        System.out.println("3- Multiplicar");
        System.out.println("4 - Dividir");
        System.out.println("0 - Sair");
        System.out.println("Escolha umas das opções: ");
    }

    public int lerOpcao(){
        return leitura.nextInt();
    }

    public double lerNumero(){
        System.out.println("Digite o número: ");
        return leitura.nextDouble();
    }
}
