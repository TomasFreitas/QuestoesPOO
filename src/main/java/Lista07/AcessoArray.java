package Lista07;

import java.util.Scanner;

public class AcessoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        System.out.println("Digite 5 números:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número [" + i + "]: ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("\nQual índice você quer acessar (0 a 4)? ");
        int indice = sc.nextInt();

        try {
            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice inválido! Escolha um valor entre 0 e " + (numeros.length - 1) + ".");
        } finally {
            sc.close();
        }
    }
}
