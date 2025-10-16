package Practices;

public class Pr2 {
    void disp(int i,int j){
        System.out.println("In 1st");
    }
    void disp(Integer... i){
        System.out.println("In Varags");
    }
    void disp(Integer i,Integer j){
        System.out.println("In Widening");
    }
    public static void main(String[] args) {
        int s1=224;
        int s2=224;
        new  Pr2().disp(s1,s2);


    }
}
