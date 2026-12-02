import java.util.*;
class Account{
    public String name;
    public String password;
    public int balance;
    Account(String name,String password){
        this.name = name;
        this.password = password;
        System.out.println("Successfully Created Your Account Named "+this.name);
        System.out.println();
        this.balance = 0;
    }
    public void Credit(int money){
        System.out.println(money+" Rs. Was Successfully Credited To Your Account");
        this.balance+=money;
    }
    public void Debit(int money){
        if(this.balance-money < 0){
            return;
        }
        System.out.println(money+" Rs. Was Successfully Debited From Your Account");
        this.balance-=money;
    }
}
public class BankingSystem{
    public static void main(String args[]) throws InterruptedException{
        System.out.println();
        ArrayList<String> names = new ArrayList<String>();
        ArrayList<String> passwords = new ArrayList<String>();
        ArrayList<Account> accounts = new ArrayList<Account>();
        Scanner sc = new Scanner(System.in);
        outer:
        while(true){
            System.out.println("*WELCOME TO KaushalPay*");
            System.out.println("1. Create A New Account\n2. Access Existing Account\n3. Close Program");
            System.out.println();
            System.out.print("Enter Your Choice : ");
            int ch = sc.nextInt();
            System.out.println();
            switch(ch){
            case 1 :
                System.out.print("Please Enter Your Username : ");
                String name2 = sc.next();
                System.out.print("Please Enter A 4 Digit PIN/Password : ");
                String password2 = sc.next();
                System.out.println();
                if((password2.length())!=4){
                    System.out.println("Invalid Password");
                    System.out.println();
                }
                else{
                    System.out.println("Creating...");
                    Thread.sleep(2000);
                    Account acc = new Account(name2,password2);
                    names.add(acc.name);
                    passwords.add(acc.password);
                    accounts.add(acc);
                }
                break;
            case 2 :
                System.out.print("Enter Your Username : ");
                String name1 = sc.next();
                int i;
                for(i = 0;i<names.size()+1;i++){
                    if(names.get(i).equals(name1)){
                        break;
                    }
                    if(i == names.size()-1){
                        System.out.println("Username Does Not Exist,Try Again");
                        System.out.println();
                        continue outer;
                    }
                }
                System.out.print("Enter Password : ");
                String password = sc.next();
                if(passwords.get(i).equals(password)){
                    System.out.println();
                    System.out.println("Logging In");
                    System.out.println();
                    Thread.sleep(2000);
                    System.out.println("Successfully Loginned");
                    System.out.println("Hey, "+names.get(i));
                    System.out.println("Current Account Balance : "+accounts.get(i).balance);
                    while(true){
                        System.out.println();
                        System.out.println("1. Credit\n2. Debit\n3. Logout");
                        System.out.println();
                        System.out.print("Enter Your Choice : ");
                        ch = sc.nextInt();
                        System.out.println();
                        int money;
                        if(ch==1){
                            System.out.println("Current Account Balance : "+accounts.get(i).balance);
                            System.out.print("Enter Money To Be Credited : ");
                            money = sc.nextInt();
                            Thread.sleep(1000);
                            accounts.get(i).Credit(money);
                            Thread.sleep(1000);
                            System.out.println("Updated Account Balance : "+accounts.get(i).balance);
                        }else if(ch==2){
                            System.out.println("Current Account Balance : "+accounts.get(i).balance);
                            System.out.print("Enter Money To Be Debited : ");
                            money = sc.nextInt();
                            Thread.sleep(1000);
                            accounts.get(i).Debit(money);
                            Thread.sleep(1000);
                            System.out.println("Updated Account Balance : "+accounts.get(i).balance);
                        }else if(ch==3){
                            System.out.println("Okay,Logging Out Of This Account");
                            System.out.println();
                            break;
                        }
                        else{
                            System.out.println("Invalid Choice,Try Again");
                            continue;
                        }
                    }
                }
                else{
                    System.out.println("Wrong Password,Try Again");
                    System.out.println();
                }
                break;
            case 3 :
                System.out.println("Successfully Exited");
                System.out.println();
                System.exit(0);
            default : System.out.println("Invalid Choice, Try Again");
            }
        }
    }
}