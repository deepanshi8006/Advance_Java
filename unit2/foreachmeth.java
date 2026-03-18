import java.util.*;
public class foreachmeth {
    public static void main(String[] args) {
    List<Integer> l = new ArrayList<>();
    l.add(34);
    l.add(67);
    l.add(66);
    l.add(10);
    l.add(64);
   // l.forEach(i-> System.out.println(i));
   // l.forEach(System.out:: println);
    l.forEach(i->{
        if(i%2==0){
            System.out.println(i);
        }
    });
    //practiceques1
    List<String> l2= new ArrayList<>();
    l2.add("hello");
    l2.add("hell");
    l2.add("world");
    l2.forEach(s->{
        System.out.println(s + "!");
    });
    //practice ques 2
    l2.forEach(s-> System.out.println(s.toUpperCase()));

    //ques3
     List<String> l3= new ArrayList<>();
    l3.add("aliya");
    l3.add("priyanshi");
    l3.add("riya");
    l3.add("amandeep");
    // l3.forEach(s-> System.out.println("hello " + s));

    //ques4
    //  l3.forEach(s-> {
    //     if(s.charAt(0)=='a'){
    //         System.out.println(s);
    //     }
    //  });

     //ques 5
      l3.forEach(s-> {
        if(s.length()>5){
            System.out.println(s);
        }
     });

     //ques6
     List<Integer> l4= new ArrayList<>();
     for(int i=0 ; i<10 ; i++){
        l4.add(i);
     }
     l4.forEach(System.out :: println);

    }
}
