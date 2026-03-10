import java.util.Scanner;

public class CalcularIdade {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o ano atual: ");

        int anoAtual = scanner.nextInt();

        System.out.print("Digite o ano de nascimento: ");

        int anoNascimento = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Você já fez aniversário esse ano?: ");

        String dataAniversario = scanner.nextLine();

        int idade;

        if (dataAniversario.equalsIgnoreCase("Não")) {

            idade = anoAtual - anoNascimento - 1;

        } else {

            idade = anoAtual - anoNascimento;

        }

        System.out.println("Você tem " + idade + " anos.");

        scanner.close();

    }

}
