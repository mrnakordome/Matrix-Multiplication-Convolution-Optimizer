import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n;
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        float[][] matrix1 = new float[n][n];
        float[][] matrix2 = new float[n][n];
        float[][] productMatrix = new float[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix1[i][j] = scanner.nextFloat();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix2[i][j] = scanner.nextFloat();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                productMatrix[i][j] = 0;
            }
        }
        for(int loop=0 ; loop<10000000 ; loop++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int k = 0; k < n; k++) {
                        productMatrix[i][j] = productMatrix[i][j] + matrix1[i][k] * matrix2[k][j];
                    }
                }
            }
        }
    }
}