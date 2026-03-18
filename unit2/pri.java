interface inter4{
    private void checkbalance(){
        System.out.println("checking balance");
    }
    default void deposit(){
        System.out.println("money deposited");
        checkbalance();
    }
}
public class pri implements inter4{
    public static void main(String[] args) {
        pri p= new pri();
        p.deposit();
    }
}
