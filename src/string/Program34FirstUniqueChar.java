package string;

import java.util.Scanner;

public class Program34FirstUniqueChar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s = sc.nextLine();

        int index = firstUniqChar(s);

        if (index != -1)
            System.out.println("First unique character is: " + s.charAt(index));
        else
            System.out.println("No unique character found");
    }

    public static int firstUniqChar(String s) {
        int[] freq = new int[26];

        s = s.toLowerCase();

        // Count frequency
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']++;
            }
        }

        // Find first unique character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z' && freq[ch - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}
