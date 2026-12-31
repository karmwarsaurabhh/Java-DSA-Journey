package conditionals;

import java.util.Scanner;

public class cuisines {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cuisine;
        int dish;
        do {
            System.out.println("Select Cuisine:\n" +
                    "Press 1 for Indian\n" +
                    "Press 2 for Chinese\n" +
                    "Press 3 for Italian\n" +
                    "Press 4 for Exit\n");
            cuisine = sc.nextInt();
            switch (cuisine){
                case 1 -> {
                    System.out.println("Indian Cuisine\n" +
                            "Select Dishes:\n" +
                            "Press 1 for Chole Bhature\n" +
                            "Press 2 for Butter Paneer Masala\n" +
                            "Press 3 for Dosa\n" +
                            "Press 4 for Biryani\n");
                    dish = sc.nextInt();
                    switch (dish){
                        case 1 -> System.out.println("Chole Bhature = 199");
                        case 2 -> System.out.println("Butter Paneer Masala = 179");
                        case 3 -> System.out.println("Dosa = 119");
                        case 4 -> System.out.println("Biryani = 249");
                    }
                }
                case 2->{
                    System.out.println("Chinese Cuisine\n" +
                            "Select Dishes:\n" +
                            "Press 1 for Chinese Hamburger\n" +
                            "Press 2 for Chow Mein\n" +
                            "Press 3 for Momo\n");
                    dish = sc.nextInt();
                    switch (dish) {
                        case 1 -> System.out.println("Hamburger = 149");
                        case 2 -> System.out.println("Chow Mein = 119");
                        case 3 -> System.out.println("Momo = 119");
                    }
                }
                case 3->{
                    System.out.println("Italian Cuisine\n" +
                            "Select Dishes:\n" +
                            "Press 1 for Pizza\n" +
                            "Press 2 for Bruschetta\n" +
                            "Press 3 for Gelato\n" +
                            "Press 4 for Panna cotta\n" );
                    dish = sc.nextInt();
                    switch (dish) {
                        case 1 -> System.out.println("Pizza = 199");
                        case 2 -> System.out.println("Bruschetta = 249");
                        case 3 -> System.out.println("Gelato = 249");
                        case 4 -> System.out.println("Panna Cotta = 279");
                    }
                }
                case 4-> {
                    System.exit(0);
                }
            }
        }while (true);
    }
}

