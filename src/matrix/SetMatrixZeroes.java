package matrix;

// LeetCode 73: Set Matrix Zeroes
// Jahan 0 hai, uski poori row aur column ko 0 kar do
public class SetMatrixZeroes {

    static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] mat = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        int rows = mat.length;
        int cols = mat[0].length;

        // Beginner approach: pehle note kar lo ki kaun si rows/columns mein 0 hai
        // Seedha 0 karne se naye 0 bhi original lagne lagenge, isliye pehle marking
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 0) {
                    zeroRow[i] = true; // ye row poori 0 hogi
                    zeroCol[j] = true; // ye column poora 0 hoga
                }
            }
        }

        // Ab marking ke hisaab se 0 kar do
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    mat[i][j] = 0;
                }
            }
        }

        System.out.println("Matrix after setting zeroes:");
        printMatrix(mat);
        // Output:
        // 1 0 1
        // 0 0 0
        // 1 0 1
    }
}
