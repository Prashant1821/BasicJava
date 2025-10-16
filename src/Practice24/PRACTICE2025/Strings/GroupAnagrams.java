package Practice24.PRACTICE2025.Strings;

import java.util.*;
import java.util.stream.Collectors;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] strs={"eat","tea","tan","ate","nat","bat"};
        Map<String,List<String>> anagramMap=new HashMap<>();
        List<List<String>> finalList=new ArrayList<>();
        for (String str :
                strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);
            anagramMap.computeIfAbsent(sortedStr,key->new ArrayList<>()).add(str);
        }
        finalList.addAll(anagramMap.values());
        System.out.println(finalList);

        String[][] finalArray = finalList.stream().map(list -> list.toArray(new String[0])).toArray(String[][]::new);
        System.out.println(Arrays.deepToString(finalArray));

        List<List<String>> anList = Arrays.stream(strs).collect(Collectors.groupingBy(str -> {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            return String.valueOf(chars);
        })).entrySet().stream().map(Map.Entry::getValue).collect(Collectors.toList());
        System.out.println(anList);

    }
}
