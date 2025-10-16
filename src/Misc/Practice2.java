package Misc;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Practice2 {

    public static void main(String[] args) {
        //Remove special characters
        String a="%$ab&c";
        String stringObtained=a.replaceAll("[^a-zA-Z0-9]","");//^ --> means anything other than
        System.out.println(stringObtained);

        //remove whitespaces
        String b="           j  av    a    S  tri    n         g    ";
        String stringObtained2 = b.replaceAll("[ ]", "");//String stringObtained2 = b.replaceAll("\\s", "");
        System.out.println(stringObtained2);

        //removing spaces before and after string
        String c=" java    ";
        String trimmedString = c.trim();
        System.out.println(trimmedString);

        //remove duplicate
        String d="programming";
        String uniqueString="";
        for (int i=0;i<d.length();i++){
            char ch = d.charAt(i);
            int index = d.indexOf(ch, i+1);
            if(index==-1){
                uniqueString+=ch;
            }

        }
        System.out.println(uniqueString);

        //Other way
        String unString="";
        for (int i=0;i<d.length();i++){

            boolean flag=false;
            for (int j=i+1;j<d.length();j++){
                if(d.charAt(i)==d.charAt(j)){
                      flag=true;
                      break;
                }

            }
            if (flag==false){
                unString+=d.charAt(i);
            }
        }
        System.out.println(unString);

        //sort string characters
        String e="mother";
        char[] charArray=e.toCharArray();
        System.out.println("Char Array:"+charArray);
        char temp;
        for (int i=0;i<charArray.length;i++){
            for (int j=i+1;j<charArray.length;j++){
                if(charArray[i]>charArray[j]){
                    temp=charArray[i];
                    charArray[i]=charArray[j];
                    charArray[j]=temp;

                }
            }
        }
        String sortedString=String.valueOf(charArray);
        System.out.println("Sorted String::"+sortedString);

        //shortcut using sort method
        String f="father";
        char[] charArray2=f.toCharArray();
        Arrays.sort(charArray2);
        System.out.println("Sorted::"+String.valueOf(charArray2));


        //Replace character with its occurence
        String g="opentext";
        String occurenceString="";
        char characterToReplace='t';
        int count=0;
        for (int i=0;i<g.length();i++){
            if(g.charAt(i)==characterToReplace){
                count++;
                g=g.replaceFirst(String.valueOf(characterToReplace),String.valueOf(count));
            }
        }
        System.out.println(g);

        //Find first non-repeated character
        String h="aabcdb";

        for (int i=0;i<h.length();i++){
            boolean flag=false;
            for (int j=0;j<h.length();j++){
                if (h.charAt(i)==h.charAt(j) && i!=j){
                    flag=true;
                    break;
                }

            }
            if (flag==false) {
                System.out.println("Char is:" + h.charAt(i));
                break;
            }
        }






    }



}
