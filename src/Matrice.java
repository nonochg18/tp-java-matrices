import java.util.Scanner;

public class Matrice {

    static Scanner sc = new Scanner(System.in);

    static int[][] litMatrice() {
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

    static int[][] additionne(int[][] a, int[][] b) {
        int[][] c = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        return c;
    }

    static int[][] multiplieParEntier(int x, int[][] a) {
        int[][] c = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                c[i][j] = x * a[i][j];
            }
        }
        return c;
    }

    static int[][] transpose(int[][] a) {
        int[][] c = new int[a[0].length][a.length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
            c[j][i] = a[i][j];
            }
        }
        return c;
    }

    static int[][] produit(int[][] a, int[][] b) {
        int[][] c = new int[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int k = 0; k < b[0].length; k++) {
                int somme = 0;
                for (int j = 0; j < b.length; j++) {
                    somme = somme + a[i][j] * b[j][k];
                }
                c[i][k] = somme;
            }
        }
        return c;
    }

    public static void main(String[] args) {
        int[][] a = litMatrice();
        int[][] b = litMatrice();
        int[][] c = produit(a, b);
        afficheMatrice(c);
    }
}
