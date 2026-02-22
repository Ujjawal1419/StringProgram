package string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Program45GroupByCharacter {
    public static void main(String[] args){
        String[] str={"abc", "xyz", "cba", "Rohan", "xab", "xzyyyy", "apple"};

        group(str);
    }
    public static void group(String[] str) {
        Map<Character, List<String>> m=new HashMap<>();
        for(String s:str){
            char key=s.charAt(0);
            m.computeIfAbsent(key, v->new ArrayList<>()).add(s);
        }
        System.out.println(m);
    }
}
