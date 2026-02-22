package string;

public class Program7ReverseEachWord {
    static void main() {
        String s="how are  you";
        System.out.println(reverseWord(s));
    }
    public static  String reverseWord(String s){
        String temp="";  String word="";

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(c!=' ')
                temp =c + temp;

            if((c==' ' || i==s.length()-1)){ //&& !temp.isEmpty()){
                word= word + temp + " ";
                temp="";
            }
        }
        return word.trim();
    }
}
