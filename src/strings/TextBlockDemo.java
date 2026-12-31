package strings;

// Syllabus Class 34: Text Blocks - multi-line string likhne ka asaan tareeka
// Teen double-quotes """ se shuru aur khatm hota hai
public class TextBlockDemo {
    public static void main(String[] args) {
        // Purana tareeka: har line par \n aur + lagana padta tha
        String oldWay = "Hello bhai\n"
                + "Java seekh rahe hain\n"
                + "DSA bhi chal raha hai";
        System.out.println(oldWay);

        System.out.println("---");

        // Text block: jaisa likho, waisa hi print hoga
        String textBlock = """
                Hello bhai
                Java seekh rahe hain
                DSA bhi chal raha hai""";
        System.out.println(textBlock);
    }
}
