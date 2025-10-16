package Misc;


import java.util.LinkedHashMap;
import java.util.Map;

public class Practice3 {

    public static void main(String[] args) {
            //Longest Substring
        String a="java";
        char[] chars = a.toCharArray();
        Map<Character,Integer> map=new LinkedHashMap<>();
        int longestSubstringLength=0;
        String longestSubstring="";
        for (int i=0;i<chars.length;i++){

            if(!map.containsKey(chars[i])){
                map.put(chars[i],i);
            }
            else{
                i=map.get(chars[i]);
                map.clear();
            }
            if(map.size()>longestSubstringLength){
                longestSubstring=map.keySet().toString();
                longestSubstringLength=map.size();
            }
        }



        System.out.println(longestSubstring);
        System.out.println(longestSubstringLength);

    }


}
