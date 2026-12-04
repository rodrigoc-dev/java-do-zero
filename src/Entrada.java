import java.util.Scanner;
public class Entrada {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String nome = sc.next();
        int idade = sc.nextInt();

        System.out.println("Olá, " + nome + "! Você tem " + idade + " anos.");
        sc.close();
    }
}