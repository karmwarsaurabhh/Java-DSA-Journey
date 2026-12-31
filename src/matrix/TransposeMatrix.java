package matrix;

// LeetCode 867: Transpose Matrix
// Transpose matlab rows ko columns bana do: result[j][i] = mat[i][j]
public class TransposeMatrix {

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
                {1, 2, 3},
                {4, 5, 6}
        }; // 2 rows, 3 columns

        int rows = mat.length;
        int cols = mat[0].length;

        // Transpose ka size ulta hoga: cols x rows (3 x 2)
        int[][] result = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = mat[i][j]; // row aur column ki jagah badal di
            }
        }

        System.out.println("Original matrix:");
        printMatrix(mat);
        System.out.println("Transpose:");
        printMatrix(result);
        // Output:
        // 1 4
        // 2 5
        // 3 6
    }
}
