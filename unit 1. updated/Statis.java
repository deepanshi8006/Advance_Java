
class Student11{
    int id;
    String name;
    static String college="KIET";
    static {
        System.out.println("this is static block");
        
    }
    Student11(int id , String name){
        this.id=id;
        this.name=name;
    }
    void display(){
        System.out.println("id " + id + " name " +name + " college name " + college);
    }
}
public class Statis{
 public static void main (String[] args){
    Student11  s1 = new Student11( 11, "ram");
    s1.display();
    Student11  s2 = new Student11( 12, "sita");
    s2.display();
    s1.college= "KIET Deemed to be University";
    s2.display();
 }
}