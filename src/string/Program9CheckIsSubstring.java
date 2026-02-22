package string;

public class Program9CheckIsSubstring {
    public static void main(String[] args){
        String s1="abacdab";
        String s2="acb";
        System.out.print(isSubstring(s1,s2));
    }
    public static boolean isSubstring(String s1,String s2){
        for(int i=0;i<s1.length()-s2.length();i++){
            int j;
            for(j=0;j<s2.length();j++){
                if(s1.charAt(i+j)!=s2.charAt(i))
                    break;
            }
            if(j==s2.length())
                return true;
        }
        return false;
    }
}
