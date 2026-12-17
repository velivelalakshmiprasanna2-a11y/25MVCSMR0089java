package week4;
class prasannadad{
    int height(){
        return 6;
    }

}
class prasanna extends prasannadad{
    int height(){
        return 7;
    }

}
public class InheritenceEx {
    public static void main(String[] args) {
        prasanna obj = new prasanna();
        obj.height();
        System.out.println(obj.height());

    }
}
/*
inheritence
acquiring properties &methods from 1 class to another class
total 5
single multi level
hierarchial
java does not support multiple &hybrid
 */
