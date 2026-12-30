package week7;
interface Payment{
    void pay();
}
class UPI implements Payment{

    @Override
    public void pay() {
        System.out.println("UPI payment");
    }
}
class Cash implements Payment{

    @Override
    public void pay() {
        System.out.println("Cash payment");
    }
}
public class interfaceExample2 {
    public static void main(String[] args) {
        Payment obj = new UPI();
        Payment obj1 = new Cash();
        obj.pay();
        obj1.pay();

    }
}
