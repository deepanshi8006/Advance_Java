import java.util.*;
public class streamapi4 {
    public static void main(String[] args) {
        List<Integer> l1= List.of(11,34,55,-34,78 , -80);
        // l1.stream().reduce((e1,e2)-> e1+e2).ifPresent(System.out::println);
        
        Optional x=l1.stream().reduce((e1,e2)-> e1+e2);
        System.out.println(x);

        //2ndway
        int sum =l1.stream().reduce(0, (e1,e2)-> e1+e2);
        System.out.println(sum);

        //ques1
        // l1.stream().reduce((e1,e2)-> e1*e2).ifPresent(System.out:: print);

        l1.stream()
        .reduce((e1, e2)-> e1>e2? e1 :e2)
            .ifPresent(System.out:: println);

        //ques3
        
        int a=l1.stream()
        .reduce(0,(i, e2)->i+1 );
        System.out.println(a);


        //quesv4

        int sum2 = l1.stream()
    .reduce(0, (sm, e) -> e % 2 == 0 ? sm + e : sm);
    System.out.println(sum2);

    //ques 5
     List<String> list = Arrays.asList("Hi", "Hello", "Java", "AI", "World" , "longest");

        String result = list.stream()
            .reduce("", (acc, str) -> {
                if (str.length() > 3) {
                    return acc + str;
                } else {
                    return acc;
                }
            });

        System.out.println(result);

        //ques6
        int res= l1.stream().reduce(1, (acc, e)->{
            if(e%2!=0){
                return acc*e;
            }else{
                return acc;
            }
        });
        System.out.println(res);

        //ques 7

        int res2= l1.stream().reduce(0 , (acc, e)->{
            if(e<0){
                return acc;
            }else{
                return acc+e;
            }
        });
        System.out.println(res2);
        

        //ques 9

        String s= list.stream().reduce("" , (acc , str)->{
            if(str.length()>acc.length()){
                acc=str;
                return acc;
            }else{
                return acc;
            }
        });
        System.out.println(s);


    }
    
}
