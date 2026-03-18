interface int1  {
    void show();
}
interface int2 {
    int cal(String s);
}
interface myInterface{
    Student get();
}
class Student{
    Student(){
        System.out.println("creating student");
    }

}
class Demo{
    //for static
    public static void display(){
        System.out.println("refernce to static");
    }
    //for non static
    public void display2(){
        System.out.println("non static reference");
    }

}
public class methodref {
    public static void main(String[] args) {
        //for static
        int1 i1= Demo::display;
        i1.show();

        // for non static
        Demo d= new Demo();
        int1 i2= d::display2;
        i2.show();

        //arbitary object , instance method
        int2 i3 = String::length;
        System.out.println(i3.cal("hello"));

        //ref to constructor
        myInterface ref= Student::new;
        System.out.println(ref.get());


    }
}
