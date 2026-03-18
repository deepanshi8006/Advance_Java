interface MathOperation{
    // int operate(int x,int y);
    // String operate(String x,String y);
    boolean operate(int x);    
}
interface CheckNumber{
    boolean isGreaterThanTen(int n);
}
interface noparam{
    void display();
}
interface isPositive{
    boolean operate(int x);
}
public class practice {
    public static void main(String[] args) {
    //ques 1  square of given number
        // MathOperation mo= (a) -> (a*a);
        // System.out.println(mo.operate(5));

    // ques 2 max of two
       //   MathOperation mo2= (a,b) -> { return Math.max(a,b);};
       //   System.out.println(mo2.operate(2, 3));

      // ques3 join two string
    //    MathOperation mo3= (a,b) -> { return a +b; };
    //    System.out.println(mo3.operate("hello", " world"));

       // ques 4 divisibility by 3
       MathOperation mo4=(a) -> {return a%3==0;};
       System.out.println(mo4.operate(4));

       //ques 5
       CheckNumber ch = (a)-> {return (a>10);};
       System.out.println( ch.isGreaterThanTen(20));

       // ques 6
       noparam no= ()->{
        System.out.println("no arguments passed");
       };
       no.display();

       //ques 7
       isPositive ip= (a)-> {return (a>0);};
       System.out.println("is greater thn zero: "  +ip.operate(-4));

    }
}
