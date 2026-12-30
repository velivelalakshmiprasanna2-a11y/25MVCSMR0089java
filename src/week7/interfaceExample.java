package week7;
interface Flyable{
    void fly();
}
class Robo implements Flyable{

    @Override
    public void fly() {
        System.out.println("Robo can fly");

    }
}
class PakshiRaja implements Flyable{

    @Override
    public void fly() {
        System.out.println("PakshiRaja can fly");
    }
}

public class interfaceExample {
    public static void main(String[] args) {
        Flyable obj=new Robo();
        Flyable obj1=new PakshiRaja();
        obj.fly();
        obj1.fly();

    }

}
//
