package matrix;

// LeetCode 48: Rotate Image (90 degree clockwise, in-place)
// Trick: pehle transpose karo, phir har row ko reverse karo
public class RotateImage {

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
                {4, 5, 6},
                {7, 8, 9}
        };
        int n = mat.length;

        // Step 1: Transpose in-place
        // Sirf upar wale triangle (j > i) ko swap karo, warna double swap ho jayega
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }

        // Step 2: Har row ko reverse karo
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = mat[i][left];
                mat[i][left] = mat[i][right];
                mat[i][right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("90 degree rotated matrix:");
        printMatrix(mat);
        // Output:
        // 7 4 1
        // 8 5 2
        // 9 6 3
    }
}
