package string;

public class Program2Concatenation {
    public static void main(String[] args ){
        String s="Abcd";
        String rev="";
        for(int i=0;i<s.length();i++){
            rev=s.charAt(i)+rev;
        }
        System.out.println(rev+" ");
    }
}
