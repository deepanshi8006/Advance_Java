record Student2(int id , String name){
    public void show(){
        System.out.println("inside record");
    }
}
public class Record {
    public static void main (String[] args){
        Student2 s1 = new Student2(1, "ram");
        System.out.println(s1.id() + " "  + s1.name());
        s1.show();
        // System.out.println(Student2);

    }
}
