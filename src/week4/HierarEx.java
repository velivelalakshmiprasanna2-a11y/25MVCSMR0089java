package week4;
class Mom{
    int height(){
        return 6;
    }

}
class Sister extends Mom{

}
class Brother extends Mom{

}

public class HierarEx {
    public static void main(String[] args) {
        Brother obj = new Brother();
        obj.height();
        System.out.println(obj.height());
        Mom obj1 = new Mom();
        obj1.height();
        System.out.println(obj.height());
        Sister obj2 = new Sister();
        obj2.height();
        System.out.println(obj.height());


    }
}
