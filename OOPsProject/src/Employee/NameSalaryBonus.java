package Employee;

public class NameSalaryBonus {

	String name;
	double salary;
	 void setData(String n, double s)  {
		 
		 name =n;
		 salary =s; 
		 
		  }
	
	 void Bonus() {
		 double bonus = salary * 0.20;
		 
		 System.out.println(name + " Bonus " + bonus);
		 System.out.println(" Total Salary = " + (salary+bonus));
		 
	 }

	
		public static void main(String[] args) {
		  
			NameSalaryBonus n = new NameSalaryBonus();
			
			n.setData("  Narsimha  ", 10000);
			n.Bonus();
			
      
	}

}
