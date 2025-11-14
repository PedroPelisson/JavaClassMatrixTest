import java.util.Scanner;

public class matriz {

    public static void main (String[] args) {

        int[][] matriz = new int[3][3];

        Scanner scanner = new Scanner(System.in);

        for (int i=0; i<matriz.length; i++) {
            for(int j=0; j< matriz[i].length; j++) {
                System.out.println("Digite o valor da linha " + i + ", coluna " + j + ":");
                matriz[i][j] = scanner.nextInt();
            }
            System.out.println();
        }

        for (int i=0; i<matriz.length; i++) {
            for(int j=0; j< matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

    }

}
