import java.util.*;
import java.util.stream.*;
public class streamapi3 {
    public static void main(String[] args) {
        List<Integer> l1= List.of(10,20,30, 35 , 10, 50 , 66 , 70 , 90);
        l1.stream().distinct().skip(2).limit(4).forEach(System.out::println);
        long c=l1.stream().count();
        System.out.println(c);

        Object ar[]=l1.stream().toArray();
        System.out.println(Arrays.toString(ar));
        
    }
}
