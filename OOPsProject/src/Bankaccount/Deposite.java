package Bankaccount;

public class Deposite {


	   double balance;
	    String deposite;
	    
	    
	    void deposite(double amount) {
	    	
	  balance = balance + amount;
	    	
	    	System.out.println("Deposited = " + amount);
	    	
	    }
	
	
	
		
		public static void main(String[] args) {
	
		
		Deposite acc = new Deposite();
		
	     acc.deposite(10000);
	acc.deposite(2000);
	
	}

}
