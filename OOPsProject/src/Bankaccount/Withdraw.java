package Bankaccount;

public class Withdraw {

	
	double Withdra=1000;
	double balance=5000;
	
	void withdraw(double Withdraw) {
		if (Withdraw <= balance) {
			
			balance =balance - Withdraw;
			
			System.out.println("Withdraw =" + balance);
		}
		else
		{
			
			System.out.println("Insufficient Balance");	
			
			
		}
    
			
	}
	
		
	
	public static void main(String[] args) {
		
		Withdraw acc = new Withdraw();
		
		acc.withdraw(500);
		acc.withdraw(1);
		 
		
		
		
	}

	
}
        
     
