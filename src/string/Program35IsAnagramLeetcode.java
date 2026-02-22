package string;

import java.util.Scanner;

public class Program35IsAnagramLeetcode {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: "); //listen  ,god
        String s = sc.nextLine();

        System.out.print("Enter second string: "); //silent , dog
        String t = sc.nextLine();

        boolean result = isAnagram(s, t);

        if (result)
            System.out.println("The strings are Anagrams");
        else
            System.out.println("The strings are NOT Anagrams");
    }

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] freq1 = getFrequency(s);
        int[] freq2 = getFrequency(t);

        for (int i = 0; i < 128; i++) {
            if (freq1[i] != freq2[i])
                return false;
        }
        return true;
    }

    public static int[] getFrequency(String s) {
        s = s.toUpperCase();   // case-insensitive

        int[] freq = new int[128]; // ASCII characters

        for (int i = 0; i < s.length(); i++)
            freq[s.charAt(i)]++;

        return freq;
    }
}
