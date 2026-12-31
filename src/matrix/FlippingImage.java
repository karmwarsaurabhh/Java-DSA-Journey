package matrix;

// LeetCode 832: Flipping an Image
// Step 1: har row ko ulta karo (reverse)
// Step 2: har 0 ko 1 aur 1 ko 0 karo (invert)
public class FlippingImage {

    static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] image = {
                {1, 1, 0},
                {1, 0, 1},
                {0, 0, 0}
        };

        for (int i = 0; i < image.length; i++) {
            // Step 1: row ko do pointers se reverse karo
            int left = 0;
            int right = image[i].length - 1;
            while (left < right) {
                int temp = image[i][left];
                image[i][left] = image[i][right];
                image[i][right] = temp;
                left++;
                right--;
            }

            // Step 2: har element ko invert karo (0 -> 1, 1 -> 0)
            for (int j = 0; j < image[i].length; j++) {
                image[i][j] = 1 - image[i][j]; // chhoti si trick
            }
        }

        System.out.println("Flipped + inverted image:");
        printMatrix(image);
        // Output:
        // 1 0 0
        // 0 1 0
        // 1 1 1
    }
}
