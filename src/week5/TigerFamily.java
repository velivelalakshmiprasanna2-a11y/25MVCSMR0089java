package week5;
class sherni{
    void eatinggame(){
        System.out.println("sherni won");
    }



}
class pulibidda extends sherni{
    void eatinggame(){
        System.out.println("pulibidda won");
    }


}
class pulichinnabidda extends pulibidda {
    void eatinggame() {
        System.out.println("pulichinnabidda won");
    }
}


public class TigerFamily {
    public static void main(String[] args) {
        pulibidda obj = new pulichinnabidda();
        obj.eatinggame();

    }
}

