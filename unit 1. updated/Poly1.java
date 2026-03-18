class Test3{
    public int sum(int x, int y){
        return x+y;
    }
    public int sum(int x, int y , int z){
        return x+y+z;
    }
}
public class poly1 {
    public static void main(String[] args){
        Test3 t= new Test3();
        System.out.println(t.sum(2,3));
        System.out.println(t.sum(2,3,4));
    }
}
