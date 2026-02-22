package string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Program46GroupByLength {
    public static void main(String[] args){
        String[] str={"abc", "xyz", "cba", "Rohan", "xab", "xzyyyy", "apple"};

        group(str);
    }
    public static void group(String[] str) {
        Map<Integer, List<String>> m=new HashMap<>();
        for(String s:str){
            int key=s.length();
            if(!m.containsKey(key))
                m.put(key, new ArrayList<>());

            m.get(key).add(s);
        }
        System.out.println(m);
    }
}
