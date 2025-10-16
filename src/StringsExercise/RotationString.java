package StringsExercise;

public class RotationString {
    public static void main(String[] args) {
        String s1="apple";
        String s2="leapp";
        boolean rotation = isRotation(s1, s2);
        System.out.println("Are strings rotation:"+rotation);
    }

    private static boolean isRotation(String s1, String s2) {
        if(s1.length()!=s2.length())
            return false;
        String temp=s1+s1;
        if(!temp.contains(s2))
            return false;

        return true;
    }
}
