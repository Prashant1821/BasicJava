package Practice24.PRACTICE2025.Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeDecodeString {
    public static void main(String[] args) {
        List<String> original = Arrays.asList("Hello", "World", "Encode:Decode", "Test#123");
        System.out.println("Original List: " + original);
        String encoded=encode(original);
        System.out.println("Encoded String:"+encoded);
        System.out.println("Decoded List:"+decode(encoded));

    }

    private static List<String > decode(String encoded) {
        List<String> decodedList=new ArrayList<>();
        int i=0;
        while(i<encoded.length())
        {
            int j=i;
            while (encoded.charAt(j)!='#')
            {
                j++;
            }
            Integer length = Integer.valueOf(encoded.substring(i, j));
            decodedList.add(encoded.substring(j+1,j+1+length));
            i=j+1+length;

        }
        return decodedList;
    }

    private static String encode(List<String> original) {
        String encoded="";
        for (String s :
                original) {
            encoded+=s.length()+"#"+s;
        }
        return encoded;
    }
}
