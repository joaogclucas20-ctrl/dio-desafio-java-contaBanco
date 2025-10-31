import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        
        // Criação do objeto Scanner para ler dados do terminal
        Scanner scanner = new Scanner(System.in);

        // Solicitação dos dados ao usuário
        System.out.println("Por favor, digite o número da Agência:");
        String agencia = scanner.nextLine();

        System.out.println("Por favor, digite o número da Conta:");
        int numero = scanner.nextInt();
        scanner.nextLine(); // consome a quebra de linha pendente

        System.out.println("Por favor, digite o nome do Cliente:");
        String nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o saldo inicial:");
        double saldo = scanner.nextDouble();

        // Exibição da mensagem final
        System.out.println(
            "Olá " + nomeCliente + 
            ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + 
            ", conta " + numero + 
            " e seu saldo " + saldo + " já está disponível para saque."
        );

        // Encerra o Scanner
        scanner.close();
    }
}

