package week2;

class Baby{
    String name;

    Baby(String name){
        this.name = name;
    }
}

public class constructorexample {
    public static void main(String[] args) {

        Baby obj = new Baby("shiv");
        System.out.println(obj.name);
    }
}

/*
constructor :it is a special type of method (but not a method)
no return type
name should be same as class name
it is called when an object is created
 */