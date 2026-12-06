
import java.util.Scanner;

public class StringEncryption {

    // 1. Check if a character is an English letter
    public static boolean isEnglishLetter(char ch) {
        return (ch >= 'A' && ch <= 'Z') ||
                (ch >= 'a' && ch <= 'z');
    }

    // 2. Check if the keyword is valid
    public static boolean isValidKeyword(String key) {

        if (key.length() == 0) {
            return false;
        }

        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);

            if (!isEnglishLetter(ch)) {
                return false;
            }
        }

        return true;
    }

    // 3. Caesar Encryption
    public static String caesarEncrypt(String text, int key) {

        StringBuilder result = new StringBuilder();

        key = key % 26;

        if (key < 0) {
            key = key + 26;
        }

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' + key) % 26);
            }
            else if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' + key) % 26);
            }

            result.append(ch);
        }

        return result.toString();
    }

    // 4. Caesar Decryption
    public static String caesarDecrypt(String text, int key) {
        return caesarEncrypt(text, -key);
    }

    // 5. Vigenere Encryption
    public static String vigenereEncrypt(String text, String key) {

        StringBuilder result = new StringBuilder();

        key = key.toUpperCase();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (isEnglishLetter(ch)) {

                int shift = key.charAt(keyIndex % key.length()) - 'A';

                if (ch >= 'A' && ch <= 'Z') {
                    ch = (char) ('A' + (ch - 'A' + shift) % 26);
                }
                else {
                    ch = (char) ('a' + (ch - 'a' + shift) % 26);
                }

                keyIndex++;
            }

            result.append(ch);
        }

        return result.toString();
    }

    // 6. Vigenere Decryption
    public static String vigenereDecrypt(String text, String key) {

        StringBuilder result = new StringBuilder();

        key = key.toUpperCase();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (isEnglishLetter(ch)) {

                int shift = key.charAt(keyIndex % key.length()) - 'A';

                if (ch >= 'A' && ch <= 'Z') {
                    ch = (char) ('A' + (ch - 'A' - shift + 26) % 26);
                }
                else {
                    ch = (char) ('a' + (ch - 'a' - shift + 26) % 26);
                }

                keyIndex++;
            }

            result.append(ch);
        }

        return result.toString();
    }

    // 7. Display the menu
    public static void printMenu() {

        System.out.println("\n===== STRING ENCRYPTION =====");
        System.out.println("1. Caesar Encryption");
        System.out.println("2. Caesar Decryption");
        System.out.println("3. Vigenere Encryption");
        System.out.println("4. Vigenere Decryption");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    // 8. Run Caesar Encryption
    public static void runCaesarEncryption(Scanner input) {

        System.out.print("Enter your text: ");
        String text = input.nextLine();

        System.out.print("Enter shift key: ");
        int key = input.nextInt();
        input.nextLine();

        System.out.println("Encrypted text: " +
                caesarEncrypt(text, key));
    }

    // 9. Run Caesar Decryption
    public static void runCaesarDecryption(Scanner input) {

        System.out.print("Enter encrypted text: ");
        String text = input.nextLine();

        System.out.print("Enter shift key: ");
        int key = input.nextInt();
        input.nextLine();

        System.out.println("Decrypted text: " +
                caesarDecrypt(text, key));
    }

    // 10. Run Vigenere Encryption
    public static void runVigenereEncryption(Scanner input) {

        System.out.print("Enter your text: ");
        String text = input.nextLine();

        System.out.print("Enter keyword: ");
        String key = input.nextLine();

        if (isValidKeyword(key)) {
            System.out.println("Encrypted text: " +
                    vigenereEncrypt(text, key));
        }
        else {
            System.out.println(
                    "Keyword must contain only English letters and cannot be empty.");
        }
    }

    // 11. Run Vigenere Decryption
    public static void runVigenereDecryption(Scanner input) {

        System.out.print("Enter encrypted text: ");
        String text = input.nextLine();

        System.out.print("Enter keyword: ");
        String key = input.nextLine();

        if (isValidKeyword(key)) {
            System.out.println("Decrypted text: " +
                    vigenereDecrypt(text, key));
        }
        else {
            System.out.println(
                    "Keyword must contain only English letters and cannot be empty.");
        }
    }

    // 12. Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice = 0;

        while (choice != 5) {

            printMenu();

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                runCaesarEncryption(input);
            }
            else if (choice == 2) {
                runCaesarDecryption(input);
            }
            else if (choice == 3) {
                runVigenereEncryption(input);
            }
            else if (choice == 4) {
                runVigenereDecryption(input);
            }
            else if (choice == 5) {
                System.out.println("Program finished.");
            }
            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();
    }
}
