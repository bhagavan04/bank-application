package bankingApplication;

public class CreateAcc {
private static int accCntr=10000;
    private int accnumber;
    private String accname;
    private double accbalance;

    public CreateAcc(  String accname, double accbalance) {
         this.accnumber=++accCntr;
        this.accname=accname;
        this.accbalance=accbalance;
    }
     public int getAccnumber() {
        return accnumber;
     }
//     public void setAccnumber(int accnumber) {
//        this.accnumber = accnumber;
//     }
    
     //deposit
     public  void deposit( double amount ) {
         accbalance+=amount;
     }
     //withdraw
    public void withdraw( double amount ) {
        if(accbalance>0 && accbalance>=amount){
            accbalance-=amount;
        }
        else{
            System.out.println("Insufficient balance");
        }
    }

    //check balance
    public double getaccbalance() {
        return accbalance;
    }



}
