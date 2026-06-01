import java.util.Scanner;
public class CaesarCipher {
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                result.append((char)((ch - 'A' + shift) % 26 + 'A'));
            }
            else if (Character.isLowerCase(ch)) {
                result.append((char)((ch - 'a' + shift) % 26 + 'a'));
            }
            else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Message: ");
        String message = sc.nextLine();
        System.out.print("Enter Shift Value: ");
        int shift = sc.nextInt();
        String encrypted = encrypt(message, shift);
        String decrypted = decrypt(encrypted, shift);
        System.out.println("\nEncrypted Text: " + encrypted);
        System.out.println("Decrypted Text: " + decrypted);
        sc.close();
    }
}