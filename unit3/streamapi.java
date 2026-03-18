import java.util.stream.*;
import java.util.*;


public class streamapi{
    public static void main(String[] args){
        int arr[]= {3,4,89,7,90};
        IntStream s = Arrays.stream(arr);
        s.forEach(x-> System.out.println(x));

        //2.values
        Stream<Integer> s2= Stream.of(2,6,45);
        s2.forEach(x-> System.out.println(x));

        //3.collections

        List<Integer> l3 = new ArrayList<>();
        l3.add(1);
        l3.add(2);
        l3.add(3);
        l3.add(4);
       Stream<Integer> s3= l3.stream();
        s3.forEach(x-> System.out.println(x));

        //example of nonstream use 

        //example using Stream
        // Stream<Integer> s4=l3.stream();
        List<Integer> l4=l3.stream().filter(x->x%2==0).map(x->x*x).collect(Collectors.toList());
        System.out.println(l4);


    }
}