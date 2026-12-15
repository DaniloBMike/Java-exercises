package exerciseOPP.Encapsulation;

public class NewAccountBank {

                //Attributes

                private String ownerName;
                private  String accountNumber;
                private  int ownerAge;
                private double balance;


                //Constructor

                public NewAccountBank (String ownerName, String accountNumber, int ownerAge) {

                        this.ownerName = ownerName;
                        this.accountNumber = accountNumber;
                        this.ownerAge = ownerAge;
                        this.balance = 0;

                }

                //Methods getter and setter

                public String getAccountNumber() {
                        return accountNumber;
                }

                public String getOwnerName() {
                        return ownerName;
                }

                public int getOwnerAge() {
                        return ownerAge;
                }

                public double getBalance() {
                        return balance;
                }

                public void setOwnerName(String newOwnerName){
                       if (!newOwnerName.isEmpty()){
                           this.ownerName = newOwnerName;
                       }
                       else {
                           System.out.println("Cannot be empty");
                       }
                }
                //Methods

                public void deposit(double amount) {

                        if (amount > 0) {
                                balance += amount;
                        } else {
                                System.out.println("Invalid input balance! ");
                        }
                }

                public boolean withdraw(double amount) {

                        if (amount > 0 && balance >= amount) {
                                balance -= amount;
                                return true;
                        }
                        else {
                                return false;
                        }

                }


                public boolean isActive() {

                        return !ownerName.isEmpty() && !accountNumber.isEmpty() && balance > 0 && ownerAge >= 18;
                }

                public void activeAccount() {

                        if (isActive()) {
                                System.out.println("Active and verified account ");
                        }
                        else {
                                System.out.println("Verified account, not active ");
                        }

                }
                public void showAccount() {
                        System.out.println("The owner name : " + getOwnerName());
                        System.out.println("The account number : " + getAccountNumber());
                        System.out.println("The owner age : " + getOwnerAge());
                        System.out.println("Your balance : " + getBalance());
                }

}
