package week5;
class prasannadad{
    void laddu(){
        System.out.println("prasannadad won");
    }


}
class prasanna extends prasannadad{
    void laddu(){
        System.out.println("prasanna won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimepolymorphismEx {
    public static void main(String[] args) {
       prasannadad obj1=new prasannadad();
      prasanna obj2=new prasanna();
        prasannadad obj=new prasanna();
        obj.laddu();
        obj2.jumka();
       /*
        prasannadad obj=new prasanna();
        reference            actual object
        */

    }
}

