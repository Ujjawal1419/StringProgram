package string;

public class Program8ReverseWordSequence {
    static void main() {
        String s="how are  you";
        System.out.println(reverseWord(s));
    }
    public static  String reverseWord(String s){
        String temp="";  String word="";

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(c!=' ')
                temp = temp + c;

            if((c==' ' || i==s.length()-1) && !temp.isEmpty()){
                word= temp + " "+ word;
                temp="";
            }
        }
        return word.trim();
    }
}
