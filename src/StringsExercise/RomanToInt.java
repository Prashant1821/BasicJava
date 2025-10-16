package StringsExercise;

public class RomanToInt {
    public static void main(String[] args) {
        String roman="IV";
        int intVal = romanToInt(roman);
        System.out.println("Integer value of "+roman+" :"+intVal);
    }

    private static int romanToInt(String roman) {
        if(roman.length()<=0)
        {
            return 0;
        }
        String[] romanArray = roman.split("");
        int result=0;
        for (int i=0;i<romanArray.length;i++)
        {
            int val = singleRomanToInt(romanArray[i]);
            if(i+1<romanArray.length)
            {
                int nextVal = singleRomanToInt(romanArray[i+1]);
                if(val>=nextVal)
                    result+=val;
                else {
                    result += nextVal - val;
                    i++;
                }
            }
            else
            {
                result+=val;
            }
        }
        return result;
    }

    private static int singleRomanToInt(String s) {
        if(s.equalsIgnoreCase("I"))
            return 1;
        else if(s.equalsIgnoreCase("V"))
            return 5;
        else if(s.equalsIgnoreCase("X"))
            return 10;
        else if(s.equalsIgnoreCase("L"))
            return 50;
        else if(s.equalsIgnoreCase("C"))
            return 100;
        else if(s.equalsIgnoreCase("D"))
            return 500;
        else if(s.equalsIgnoreCase("M"))
            return 1000;
        else
            return -1;
    }

}
