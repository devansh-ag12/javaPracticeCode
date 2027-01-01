import java.util.*;

public class MatrixArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();
        int[][] mat = new int[3][3];
        int num = 1;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                mat[i][j] = num;
                num++;
            }
        }
        // System.out.println(diagSum(mat));
        printMat(mat);
        // spiralMatrix(mat);
        searchInSortedMatrix(mat, 4);
    }

    public static void printMat(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + "---------");
            }
            System.out.println();
        }
    }

    public static boolean searchMat(int[][] mat, int key) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == key) {
                    System.out.println("The key was found at " + i + ", " + j + ".");
                    return true;
                }
            }

        }
        System.out.println("The key was not found..");
        return false;
    }

    public static void spiralMatrix(int[][] mat) {
        int endR = mat.length - 1;
        int startC = 0;
        int startR = 0;
        int endC = mat[0].length - 1;
        while (startR <= endR && startC <= endC) {
            for (int i = startC; i <= endC; i++) {
                System.out.print(mat[startR][i] + " ");
            }
            for (int i = startR + 1; i <= endR; i++) {
                System.out.print(mat[i][endC] + " ");
            }
            if (startR < endR) {
                for (int i = endC - 1; i >= startC; i--) {
                    System.out.print(mat[endR][i] + " ");
                }
            }
            if (startC < endC) {
                for (int i = endR - 1; i >= startR + 1; i--) {
                    System.out.print(mat[i][startC] + " ");
                }
            }
            startC++;
            startR++;
            endC--;
            endR--;
        }
    }

    public static int diagSum(int[][] mat) {
        int sum = 0;
        for (int i = 0; i < mat.length; i++) {
            sum += mat[i][i];
            if (i != mat.length - 1 - i) {
                sum += mat[i][mat.length - 1 - i];
            }
        }
        return sum;
    }

    public static boolean searchInSortedMatrix(int[][] mat, int key) {
        int n = mat.length - 1;
        int m = mat[0].length - 1;
        int i = n;
        int j = 0;
        while (i>=0 && j<=m) {
            if (mat[i][j] == key) {
                System.out.println("The indices are " + i + ", " + j);
                return true;
            } else if (mat[i][j] < key) {
                j++;
            } else {
                i--;
            }
        }
        System.out.println("Not found!");
        return false;
    }
}