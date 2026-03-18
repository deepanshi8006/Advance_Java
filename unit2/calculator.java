interface calculate{
    int calculating(int x, int y);

}
public class calculator {
    public static void main(String[] args) {
        calculate add = ( a,b) -> a+b;
        calculate sub= ( a,b) -> a-b;
        calculate mul= ( a,b) -> a*b;
        calculate div= ( a,b) -> a/b;
      System.out.println("addition: " + add.calculating(5, 10));
      System.out.println("Subtraction: " + sub.calculating(5, 10));
      System.out.println("multiplication: " + mul.calculating(5, 10));
      System.out.println("division: " + div.calculating(5, 10));
    }
}
