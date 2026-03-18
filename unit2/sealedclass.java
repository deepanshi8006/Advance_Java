sealed class vehicle permits Car, Bike{
    public void start(){
        System.out.println("Vehicle Started");
    }
}
 final class Car extends vehicle{
    public void run(){
        System.out.println("car is running");
    }
}
sealed class Bike extends vehicle permits Scooter{
    public void run (){
        System.out.println("Bike is running");
    }
}
final class Scooter extends Bike{
    public void run(){
        System.out.println("Scooter is running");
    }
}
    public class sealedclass {
    public static void main(String[] args) {
        vehicle v= new vehicle();
        v.start();
        Bike b= new Bike();
        b.run();
        Scooter sc= new Scooter();
        sc.run();
    }
}
