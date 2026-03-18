import java.util.*;
interface compare{
    // // int solve(int a , int b);
    // void solve(int a);
    void solve(int a);
}
public class practice {
    
    public static void main (String[] args){
        //ques1
        //  compare c1 = (int a, int b)->{if(a>b){ return a;} else{return b;}};
        //  System.out.println(c1.solve(4, 3));

         //ques2
         ArrayList<Integer> ls = new ArrayList<>();
         ls.add(1);
         ls.add(3);
         ls.add(7);
         ls.add(6);

         ls.forEach( a-> System.out.println(a));

         //ques3

         compare c2= (int a)-> { if(a>4 && a<10) System.out.println("Yes number lies between 4 and 10");};
         c2.solve(6);

         //ques4
         Collections.sort(ls);
         Collections.reverse(ls);
         ls.forEach(a->System.out.println(a));


         char c = '-';
         





    }
}
