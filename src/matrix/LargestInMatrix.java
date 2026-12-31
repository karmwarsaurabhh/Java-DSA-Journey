package matrix;

// Matrix mein sabse bada element dhoondho
public class LargestInMatrix {
    public static void main(String[] args) {
        int[][] mat = {
                {3, 7, 2},
                {9, 1, 5},
                {4, 8, 6}
        };

        // Pehle element ko hi sabse bada maan lo
        int largest = mat[0][0];
        int rowIndex = 0;
        int colIndex = 0;

        // Poori matrix ghumo, jo element bada mile use yaad rakho
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] > largest) {
                    largest = mat[i][j];
                    rowIndex = i;
                    colIndex = j;
                }
            }
        }

        System.out.println("Largest element = " + largest); // 9
        System.out.println("Position: row " + rowIndex + ", column " + colIndex);
    }
}
