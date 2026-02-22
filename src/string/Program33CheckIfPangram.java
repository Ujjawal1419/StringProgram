package string;

import java.util.Scanner;

public class Program33CheckIfPangram {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s = sc.nextLine();

        boolean result = checkIfPangram(s);

        if (result)
            System.out.println("The given string is a Pangram");
        else
            System.out.println("The given string is NOT a Pangram");
    }

    public static boolean checkIfPangram(String sentence) {
        if (sentence.length() < 26)
            return false;

        int[] freq = getFrequency(sentence);

        for (int i = 0; i < 26; i++) {
            if (freq[i] == 0)
                return false;
        }
        return true;
    }

    public static int[] getFrequency(String sentence) {
        int[] freq = new int[26];

        sentence = sentence.toLowerCase();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']++;
            }
        }
        return freq;
    }
}
