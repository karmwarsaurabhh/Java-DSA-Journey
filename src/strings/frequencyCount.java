package strings;

public class frequencyCount {
    static void main(String[] args) {
        String s = "ajhdssasad";
        int freq[] = new int [26];

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        for(int i = 0; i < freq.length; i++){
            if(freq[i] != 0)
                System.out.println((char)(i+97) + " - "+freq[i]);
        }

    }
}
