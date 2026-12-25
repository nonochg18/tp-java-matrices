import java.util.Scanner;

public class Matrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nombre de lignes ?");
        int m = sc.nextInt();

        System.out.println("Nombre de colonnes ?");
        int n = sc.nextInt();

        int[][] a = new int[m][n];

                for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println("Valeur ligne " + i + " colonne " + j + " ?");
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrice de " + m + " lignes et " + n + " colonnes");
                for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}