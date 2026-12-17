package week2;
class bank{
    int amount;

    void deposit(int a){

        this.amount=a;
    }
    void checkbalance(){
        System.out.println(this.amount);
    }
    void withdraw(int b){
        if(this.amount>=b){
            this.amount=this.amount-b;
            System.out.println("withdraw successfull");
        }
        else{
            System.out.println("insufficient balance");
        }
        System.out.println(amount-500);
    }

}

public class BankExample {
    public static void main(String[] args) {
        bank obj=new bank();
        obj.deposit( 500);
        obj.checkbalance();
        obj.withdraw(1000);


    }
}