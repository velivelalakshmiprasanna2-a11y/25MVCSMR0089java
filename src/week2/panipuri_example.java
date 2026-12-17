package week2;
class ChatBandar{
    int puri = 6;
    int katlet = 1;

    void katletmaking(){
        System.out.println(katlet);
    }
    void purimaking(){
        System.out.println(puri);
    }
}

public class panipuri_example {
    public static void main(String[] args) {
        ChatBandar obj = new ChatBandar();
        obj.katletmaking();
        obj.purimaking();
    }
}