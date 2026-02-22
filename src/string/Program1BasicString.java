package string;

public class Program1BasicString {
    public static void main(String[] args){
        String s="Abcd";

        System.out.println(s.length());       //4
        System.out.println(s.charAt(0));      //'A'
        System.out.println(s.toUpperCase());  //ABCD
        System.out.println(s);               // Abcd
        System.out.println(s.toLowerCase());  //abcd
        System.out.println(s.equals("abcd"));  //false
        System.out.println(s.equalsIgnoreCase("abcd")); //true
        System.out.println(s.substring(1)); //bcd
        System.out.println(s.substring(1,2)); //b
        System.out.println(s.substring(0,2)); //Ab
    }
}
