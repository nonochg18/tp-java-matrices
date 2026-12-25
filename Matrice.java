import java.util.Scanner;

public class Matrice {

    static int[][] litMatrice() {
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
        return a;
    }

    static void afficheMatrice(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] a = litMatrice();
        afficheMatrice(a);
    }
}
