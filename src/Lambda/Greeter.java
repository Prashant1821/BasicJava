package Lambda;

public class Greeter {

    public void perform(Greeting greeting){
        greeting.greet();
    }
    public static void main(String[] args) {

        //Anonymous Inner Class: Its an implementation of interface as below inner class is an impl of Greeting interface
        Greeting greeting=new Greeting() {
            @Override
            public void greet() {
                System.out.println("Hello World from anon. inner class");
            }
        };
        greeting.greet();

        //Passing implementation/instance of Greeting to perform() method
        Greeter g=new Greeter();
        g.perform(greeting);


        //Lambda expression can be considered another way to write Anon. inner class
        Greeting lambdaGreet = () -> System.out.println("Hello World from Lambda");
        //Here we can consider lambda function as implementation/instance of Greeting interface
        lambdaGreet.greet();

        //Passing implementation/instance of Greeting which is lambda in above case to perform() method
        g.perform(lambdaGreet);





        //Addition using lambda
        Addition additionlLambda=(a,b)->a+b;
        System.out.println("Addition using lambda:"+additionlLambda.add(10,20));





    }
}
