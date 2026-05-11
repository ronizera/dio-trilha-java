import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o numero: ");
        int numero = sc.nextInt();
        sc.nextLine();

        System.out.println("Insira a agencia:");
        String agencia = sc.nextLine();

        System.out.println("Insira seu nome:");
        String nomeCliente = sc.nextLine();

        System.out.println("Saldo:");
        double saldo = sc.nextDouble();

        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua  agência é  " + agencia + ", conta " + numero + " e seu saldo " + saldo + " já esta disponivel para saque.");
        sc.close();
    }
}