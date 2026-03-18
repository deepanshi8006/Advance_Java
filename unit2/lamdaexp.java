 @FunctionalInterface
 interface Add{
    int addition(int a, int b);
}
interface ZeroParameter{
    String display();
}
interface oneParam {
    public int display(int x);
}

public class lamdaexp {
    public static void main(String[] args) {
        //with two parameters
        Add add= (a, b) -> a + b;
        int result= add.addition(10,20);
        System.out.println("Sum :" +result);

        
        //with zero parameters
        ZeroParameter zp=()->{
            System.out.println("zero parameter lambda expression");
            return "hello world";
        };
        // ZeroParameter zp2=() -> "hello world2";
        ZeroParameter zp2=() -> {return "hello world2";};
        String s= zp.display();
        System.out.println(s);
        zp.display();
        System.out.println(zp2.display());


        //with one parameter
        oneParam p3=(a)-> a*a;
        System.out.println("square: "+ p3.display(4));
    }
}
