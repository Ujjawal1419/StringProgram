package string;

import java.util.*;

public class Program44GroupByAnagrams {

    public static void main(String[] args){
      String [] str={"abc","xyz","cba","rohan","xzy","xzyyyy","horan"};
      group(str);
    }
    public static void group(String[] str){
        Map<String, List<String>> m= new HashMap<>();
        for(String s:str){
            char[] c=s.toCharArray();
            Arrays.sort(c);
            String key= new String(c);
            m.computeIfAbsent(key,v-> new ArrayList<>()).add(s);
        }
        System.out.println(m.values());
    }
}
