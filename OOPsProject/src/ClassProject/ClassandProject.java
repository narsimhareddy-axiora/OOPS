package ClassProject;

public class ClassandProject {

	int eid;
	String ename;
	String des;
	int sal;
	

	
		void display() {
			
			System.out.println(eid);
			System.out.println(ename);
			System.out.println(des);
		    System.out.println(sal);	
		}
	
	
	public static void main(String[] args) {


		
		ClassandProject emp1 = new ClassandProject();
		
		emp1.eid=101;
		emp1.ename="Narsimha";
		emp1.des="Manager";
		emp1.sal = 30000;
		emp1.display();
		
		
		
		ClassandProject emp2 = new ClassandProject();
		
		emp2.eid=103;
		emp2.ename="Ramesh";
		emp2.des="Engineer";
        emp2.sal= 25000;
        emp2.display();
        
        
		
	}

}
