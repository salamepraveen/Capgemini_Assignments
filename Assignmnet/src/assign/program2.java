package assign;
import java.util.*;

class DigitalWallet{
	
	private double balance;
	private double dailyLimit;
	private List<String> history =new ArrayList();
	
	public DigitalWallet(double balance) {
		this.balance=balance;
	}
	
	public void setDailyLimit(double limit) {
		this.dailyLimit=limit;
		System.out.println("Daily limit set to Rs" + limit);
	}
	
	public void addMoney(double amount) {
		this.balance+=amount;
		history.add("Added Rs"+amount);
		System.out.println("Money added "+amount);
	}
	
	public void transfer(double amount) {
		if(amount>dailyLimit) {
			System.out.println("Daily limit reached & transfer failed");
			history.add("Transfer failed"+amount);
		}else if(amount>balance) {
			System.out.println("Insufficient balance");
			history.add("Transfer failed"+amount);
		}else {
			balance = balance-amount;
			System.out.println("Tansfered  successfully"+ amount);
			history.add("Transfered succesfully"+amount);
		}
	}
	
	public void checkBalance() {
		System.out.println("Balance: "+balance);
	}
	
	public void viewHistory() {
		System.out.println("Transaction Histyr");
		for(String i:history) {
			System.out.println(i);
		}
	}
}









class Customer {
    double calculateDiscount(double amount) {
        return amount;
    }
}

class RegularCustomer extends Customer {
    double calculateDiscount(double amount) {
        return amount * 0.95;
    }
}

class PremiumCustomer extends Customer {
    double calculateDiscount(double amount) {
        return amount * 0.85;
    }
}

class CorporateCustomer extends Customer {
    double calculateDiscount(double amount) {
        return amount * 0.80;
    }
}





abstract class Loan {
    double loanAmount;
    int creditScore;

    abstract void checkEligibility();
    abstract void calculateEMI();
    abstract void approveLoan();
}

class HomeLoan extends Loan {

    public void checkEligibility() {
        if (creditScore >= 700) {
            System.out.println("Eligibility check passed");
        } else {
            System.out.println("Eligibility check failed");
        }
    }

    public void calculateEMI() {
        double rate = 8.0; // 8% interest
        int years = 10;

        double emi = (loanAmount * rate * years) / 100;
        System.out.println("EMI calculated: ₹" + emi);
    }

    public void approveLoan() {
        if (creditScore >= 700) {
            System.out.println("Loan approved");
        } else {
            System.out.println("Loan rejected");
        }
    }
}



public class program2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DigitalWallet wall=new DigitalWallet(0);
		wall.addMoney(10000);
		wall.setDailyLimit(5000);
		wall.transfer(2000);
		wall.checkBalance();
		wall.viewHistory();
		
		
        Customer customer = new PremiumCustomer(); 

        double orderAmount = 10000;
        double finalPrice = customer.calculateDiscount(orderAmount);

        System.out.println("Premium discount applied");
        System.out.println("Final payable amount: ₹" + finalPrice);
        
        
        
        Loan loan = new HomeLoan(); 

        System.out.print("Enter Loan Amount: ");
        loan.loanAmount = 2000000;

        System.out.print("Enter Credit Score: ");
        loan.creditScore = 780;

        loan.checkEligibility();
        loan.calculateEMI();
        loan.approveLoan();


	}

}
