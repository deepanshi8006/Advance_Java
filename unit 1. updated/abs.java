
abstract class Shape{
    abstract public void calculate(int x, int b);
    public void show(){
        System.out.println("this is shape refered");
    }
}
class Rectangle extends Shape{
    public void calculate(int l , int b){
        int area = l*b;
        System.out.println("area : " + area);
    }
}

interface i11{
    public void calculate(int x);
}
class Square implements i11{
    public void calculate(int x){
        int area = x*x;
        System.out.println("area : " +area);
    }
}
public class abs {
    public static void main(String[] args) {
        Shape s = new Rectangle();
        s.calculate(2, 3);
        s.show();

        i11 s2= new Square();
        s2.calculate(2);
    }
}
