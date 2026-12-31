package matrix;

// 2D Array basics: banana, matrix form mein print karna, dono diagonals ka sum
public class MatrixBasics {

    // Helper method: matrix ko rows mein print karta hai
    static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {          // i = row number
            for (int j = 0; j < mat[i].length; j++) {   // j = column number
                System.out.print(mat[i][j] + " ");
            }
            System.out.println(); // ek row khatam, nayi line
        }
    }

    public static void main(String[] args) {
        // Tareeka 1: values ke saath seedha 2D array banana (3 rows, 3 columns)
        int[][] mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Tareeka 2: pehle size do, phir values bharo
        // int[][] mat = new int[3][3];
        // mat[0][0] = 1;  // pehli row, pehla column

        System.out.println("Matrix:");
        printMatrix(mat);

        System.out.println("Rows = " + mat.length);        // total rows
        System.out.println("Columns = " + mat[0].length);  // pehli row ke columns

        // Primary diagonal: jahan row == column (1, 5, 9)
        int primarySum = 0;
        for (int i = 0; i < mat.length; i++) {
            primarySum += mat[i][i];
        }

        // Secondary diagonal: jahan row + column == n - 1 (3, 5, 7)
        int secondarySum = 0;
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            secondarySum += mat[i][n - 1 - i];
        }

        System.out.println("Primary diagonal sum = " + primarySum);     // 15
        System.out.println("Secondary diagonal sum = " + secondarySum); // 15
    }
}
