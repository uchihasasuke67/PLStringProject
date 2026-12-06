
import java.util.Scanner;

public class StringEncryption {

    // Caesar Encryption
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

    // Caesar Decryption
    public static String caesarDecrypt(String text, int key) {
        return caesarEncrypt(text, -key);
    }

    // Vigenere Encryption
    public static String vigenereEncrypt(String text, String key) {
        StringBuilder result = new StringBuilder();

        key = key.toUpperCase();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch) &&
                    ((ch >= 'A' && ch <= 'Z') ||
                            (ch >= 'a' && ch <= 'z'))) {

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

    // Vigenere Decryption
    public static String vigenereDecrypt(String text, String key) {
        StringBuilder result = new StringBuilder();

        key = key.toUpperCase();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch) &&
                    ((ch >= 'A' && ch <= 'Z') ||
                            (ch >= 'a' && ch <= 'z'))) {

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

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n===== STRING ENCRYPTION =====");
            System.out.println("1. Caesar Encryption");
            System.out.println("2. Caesar Decryption");
            System.out.println("3. Vigenere Encryption");
            System.out.println("4. Vigenere Decryption");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter your text: ");
                String text = input.nextLine();

                System.out.print("Enter shift key: ");
                int key = input.nextInt();
                input.nextLine();

                System.out.println("Encrypted text: "
                        + caesarEncrypt(text, key));

            }
            else if (choice == 2) {

                System.out.print("Enter encrypted text: ");
                String text = input.nextLine();

                System.out.print("Enter shift key: ");
                int key = input.nextInt();
                input.nextLine();

                System.out.println("Decrypted text: "
                        + caesarDecrypt(text, key));

            }
            else if (choice == 3) {

                System.out.print("Enter your text: ");
                String text = input.nextLine();

                System.out.print("Enter keyword: ");
                String key = input.nextLine();

                if (key.length() > 0) {

                    boolean valid = true;

                    for (int i = 0; i < key.length(); i++) {
                        char ch = key.charAt(i);

                        if (!((ch >= 'A' && ch <= 'Z') ||
                                (ch >= 'a' && ch <= 'z'))) {
                            valid = false;
                        }
                    }

                    if (valid) {
                        System.out.println("Encrypted text: "
                                + vigenereEncrypt(text, key));
                    }
                    else {
                        System.out.println("Keyword must contain only English letters.");
                    }

                }
                else {
                    System.out.println("Keyword cannot be empty.");
                }

            }
            else if (choice == 4) {

                System.out.print("Enter encrypted text: ");
                String text = input.nextLine();

                System.out.print("Enter keyword: ");
                String key = input.nextLine();

                if (key.length() > 0) {

                    boolean valid = true;

                    for (int i = 0; i < key.length(); i++) {
                        char ch = key.charAt(i);

                        if (!((ch >= 'A' && ch <= 'Z') ||
                                (ch >= 'a' && ch <= 'z'))) {
                            valid = false;
                        }
                    }

                    if (valid) {
                        System.out.println("Decrypted text: "
                                + vigenereDecrypt(text, key));
                    }
                    else {
                        System.out.println("Keyword must contain only English letters.");
                    }

                }
                else {
                    System.out.println("Keyword cannot be empty.");
                }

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
