import java.util.*;
import java.util.stream.*;

class student{
    int id;
    String name;

    student(int id , String name){
        this.id=id;
        this.name=name;
    }
}
//forqueslast

class employee{
    String name;
    int salary;
    employee(String name,int salary){
        this.name=name;
        this.salary=salary;
    }
}

public class steamapipractice {
    public static void main(String[] args) {
        List<student> stud = Arrays.asList(
            new student(1, "xyz"),
            new student(2, "ayz"),
            new student(3, "byz")
        );
        List<String> names=stud.stream().map(s->s.name).collect(Collectors.toList());
        System.out.println(names);

        //queslast

        List<employee> emp= Arrays.asList(
            new employee("deep", 60000),
            new employee("riya",70000),
            new employee("khushi", 800000)

        );
        List<String> names2= emp.stream().filter(x->x.salary>60000).map(x->x.name.toUpperCase()).collect(Collectors.toList());

        System.out.println(names2);
    }
}
