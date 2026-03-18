class employee{
    int id;
    String name;
    employee(){
        System.out.println("no arg constructor");
        id=23;
    }
    //parameterized
    employee(int id ,  String name){
        this.id=id;
        this.name= name;
        System.out.println(id + " " + name);
    }
    //copyconstructor
    employee(employee e){
        this.id= e.id;
        this.name= e.name;
        System.out.println( "copied " +id + " " + name);
    }
}
public class construct {
    public static void main(String[] args){
    employee s1 = new employee();
    System.out.println(s1.id);

    employee s2 = new employee(101, "deep");
    // System.out.println(s2.id);
    //copy constructor
    employee s3 = new employee(s2);
    
    }
    
}
