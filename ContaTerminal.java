import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            double saldo = 237.48;

            System.out.println("Digite o número da conta !");
            int numberAccount = scanner.nextInt();

            System.out.println("Por favor, digite o número da Agência !");
            String number = scanner.next();

            System.out.println("informe o seu nome !");
            String name = scanner.next();

            System.out.println("Olá " + name + ", obrigado por criar uma conta em nosso banco, sua agência é " + number + " conta " + numberAccount + " e seu saldo " + saldo + " já está disponível para saque");
        }

}
