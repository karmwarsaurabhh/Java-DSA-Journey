package matrix;

// Jagged Array: har row ki length alag-alag ho sakti hai
public class JaggedArray {
    public static void main(String[] args) {
        // Pehle sirf rows ki sankhya batao, columns baad mein har row ke alag
        int[][] jagged = new int[3][]; // 3 rows, columns abhi fix nahi

        jagged[0] = new int[]{1, 2};          // pehli row mein 2 elements
        jagged[1] = new int[]{3, 4, 5, 6};    // dusri row mein 4 elements
        jagged[2] = new int[]{7};             // teesri row mein sirf 1 element

        // Traversal: andar wale loop mein mat[i].length use karo,
        // kyunki har row ki length alag hai. Yahi jagged array ki khaasiyat hai.
        System.out.println("Jagged array:");
        for (int i = 0; i < jagged.length; i++) {
            System.out.print("Row " + i + " (length " + jagged[i].length + "): ");
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }
}
