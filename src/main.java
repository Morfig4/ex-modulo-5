import java.util.Scanner;
public class main {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("==============================");
        System.out.println("   Bem-vindo ao meu programa  ");
        System.out.println("==============================");

        System.out.println("Gentileza digite seu nome completo: " );
        String nome = scanner.nextLine();

        System.out.println("Agora informe seu CPF (apenas números): ");
        String cpf = scanner.nextLine();

        System.out.println("Informe sua idade: ");
        int idade = scanner.nextInt();

        System.out.println("Qual a sua altura: ");
        double altura = scanner.nextDouble();

        System.out.println("Qual seu peso?");
        double peso = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Estado civil: " );
        String estadoCivil = scanner.nextLine();


        System.out.println("Suas informações foram salvas.");
        System.out.println("Confira.");

        System.out.println("Seu nome é " + nome + " do cpf " + cpf + " você tem " + idade + " anos de idade" + ",altualmente está com " + altura + "m de altura e pesando " + peso + "kg" + " e está " + estadoCivil);



        scanner.close();
    }
}
