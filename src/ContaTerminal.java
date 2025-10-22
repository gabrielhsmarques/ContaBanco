import java.util.Scanner;

public class ContaTerminal{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Por favor, insira o numero da Conta:");
        int numero = sc.nextInt();
        sc.nextLine();
        System.out.println("Por favor, insira a agencia:");
        String agencia = sc.nextLine();
        System.out.println("Por favor, insira seu nome completo:");
        String nomeCliente = sc.nextLine();
        System.out.println("Por favor, insira o saldo:");
        float saldo = sc.nextFloat();
            
        System.out.println("Olá "+ nomeCliente +", obrigado por criar uma conta em nosso banco, sua agência é "+ agencia +", conta "+ numero +" e seu saldo "+ saldo +" já está disponível para saque");
        
        sc.close();

    }
}
