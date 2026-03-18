interface addnumb {
    int operate(int a, int b); 
}
interface maxnumb {
    int operate(int a, int b); 
}
interface evoddnumb {
    int operate(int a); 
}
interface MathUtil{
    static int  add(int a , int b){
        return a*b;
    }
    static int  max(int a , int b){
        return Math.max(a,b);
    }
    static boolean  evodd(int a ){
        return a%2==0;
    }
}

public class practiceques {
    public static void main(String[] args) {
       addnumb add = MathUtil:: add.operate(2,3); 
    }
    
}
