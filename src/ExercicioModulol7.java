import java.util.Scanner;

public class ExercicioModulol7 {

    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("Olá! Seja bem vindo ao exercício do Módulo 7!");
            System.out.println("Por favor, escolha dois números, e nós lhe diremos qual é o maior!");

            System.out.println("Primeiro Número:");
            int primeironumero = scanner.nextInt();

            System.out.println("Segundo Número:");
            int segundonumero = scanner.nextInt();

            scanner.close();

            if (primeironumero == segundonumero){
                System.out.println("Os números são iguais!");
            } else if (primeironumero > segundonumero){
                System.out.println("O maior número é: " + primeironumero);
            } else {
                System.out.println("O maior número é: " + segundonumero);
            }

        }

    }
