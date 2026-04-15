package Student;

public class NameMarksGrade {

	String name;
	int marks;
	
	
	void setdata(String n, int m) {
		
		
		name = n;
		marks = m;
				
	}
	void Grade() {
		
		if(marks >= 90)
		System.out.println(name + "Grade = A");
		else if(marks >= 75)
		System.out.println(name + " Grade = B");
		else if (marks >= 60)
			System.out.println(name + "Grade = C  ");
		else
			System.out.println(name + "Grade = Fail ");
		
					}
		
	
	public static void main(String[] args) {
		
		NameMarksGrade s = new NameMarksGrade();
		s.setdata(" Narsimha ",  90);
		s.Grade();
	}

}
