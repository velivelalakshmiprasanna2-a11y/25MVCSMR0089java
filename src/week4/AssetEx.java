package week4;
class nagababu{
    int asset(){
        return 10000;
    }

}
class Prasanna extends nagababu{
    int asset(){
        return 20000;
    }

}

public class AssetEx {
    public static void main(String[] args) {
        nagababu obj = new nagababu();
        System.out.println(obj.asset());
        Prasanna obj1 = new Prasanna();
        System.out.println(obj1.asset());


    }
}
