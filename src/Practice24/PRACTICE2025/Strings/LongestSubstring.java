package Practice24.PRACTICE2025.Strings;

public class LongestSubstring {
    public static void main(String[] args) {
        String str="pwwkew";

        String maxStr="";
        String tempStr="";
        for (int i=0;i<str.length();i++)
        {
            int position=tempStr.indexOf(str.charAt(i));
            if(position!=-1) {
                tempStr=tempStr.substring(position+1);
            }
            tempStr+=str.charAt(i);
            if(tempStr.length()>maxStr.length())
            {
                maxStr=tempStr;
            }
        }

        System.out.println("Longest substring:"+maxStr);
    }
}
