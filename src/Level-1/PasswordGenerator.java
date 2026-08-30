import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*()_-+=<>?/";

        String characters = "";

        System.out.println("======== Random Password Generator =========");

        System.out.print("Enter Password length: ");
        int length = sc.nextInt();

        System.out.print("Include lowercase letters? (Y/N): ");
        char lower = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Include uppercase letters? (Y/N): ");
        char upper = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Include numbers? (Y/N):");
        char num = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Include special characters?(Y/N): ");
        char sp = Character.toUpperCase(sc.next().charAt(0));

        if (lower == 'Y') {
            characters += lowercase;
        }
        if (upper == 'Y') {
            characters += uppercase;
        }
        
        if (num == 'Y') {
            characters += numbers;
        }

        if (sp == 'Y') {
            characters += special;
        }
        
        if (characters.length() == 0) {
            System.out.println("Enter:Please select at least one character type.");
            sc.close();
            return;
        }

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }

        System.out.println("\nGenerated Password: " + password);

        sc.close();
        
    }
}