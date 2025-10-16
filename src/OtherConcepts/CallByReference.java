package OtherConcepts;

public class CallByReference {
    int a;
    void display(int b){
        b=b+50;//changes will be in the local variable only will not be reflected in called method
    }

    void display2(CallByReference c){
        c.a=100;//as we are passing object so changes will be made to object's instance variable
    }

    public static void main(String[] args) {
        CallByReference callByReference=new CallByReference();
        callByReference.a=50;
        System.out.println("Value of a:"+callByReference.a);
        callByReference.display(50);
        System.out.println("Value of a in call by value:"+callByReference.a);

        callByReference.display2(callByReference);
        System.out.println("Value of a in call by reference:"+callByReference.a);

    }
}
