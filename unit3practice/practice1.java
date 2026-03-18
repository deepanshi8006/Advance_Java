import java.util.*;
import java.util.stream.*;

public class practice1{
    public static void main (String[] args){
        //ques1 
        ArrayList<String> ls = new ArrayList<>();
        ls.add("riya");
        ls.add("Deeps");
        ls.add("Deeps");
        ls.add("Akanksha");
        ls.add("Khushi");

        ls.stream().distinct().forEach(n->System.out.println(n.toUpperCase()));

        //ques2
        ArrayList<Integer> ls2 = new ArrayList<>();
        ls2.add(1);
        ls2.add(2);
        ls2.add(4);
        ls2.add(6);
        ls2.add(8);
        ls2.add(6);
        ls2.add(2);
        ls2.add(1);

        List<Integer> l3=ls2.stream().limit(5).toList();
        System.out.println(l3);


        //ques3
        ls.stream().filter(s->s.length()>4).limit(3).forEach(System.out::println);

        //ques4

        ls2.stream().filter(n->n%2==0).skip(5).forEach(System.out::println);

        //ques 5
        ls.stream().filter(s->s.charAt(0)=='A').forEach(System.out:: println);


    }
}