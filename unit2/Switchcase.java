public class Switchcase{

    public static void main(String[] args) {
        int a=1;
        int b=2;
        char ch = '+';
        int result =switch(ch){
            case'+'->a+b;
            case'-'->a-b;
            case'*'->a*b;
            case'/'->a/b;
            default->-1;      
        };
        System.out.println(result);
    
    String day ="monday";
    int d= switch(day){
        case "monday" , "friday" , "sunday"->6;
        case "tuesday"->7;
        case "wednesday"->9;
        case "thursday" , "saturday" ->8;
        default->-1;
    };
     String month="january";
    String season = switch(month){
        case "november" , "december" , "january" , "february"->{
           System.out.println("greetings of the day");
           yield "winter";
        }
        case "june" , "july"->{
           System.out.println("greetings of the day");
           yield "summer";
        }
        default -> {
            yield "invalid month";
        }
    };
    System.out.println(season);

}


}