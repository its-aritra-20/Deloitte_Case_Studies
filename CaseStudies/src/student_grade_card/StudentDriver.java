package student_grade_card;

public class StudentDriver {
	public static void main(String[] args) {
		StudentRegistry s=new StudentRegistry();
		s.addStudent("Aritra", "B");
		s.addStudent("Aritra", "B");
		s.addStudent("Aritra", "B");		
		s.addStudent("Chakraborty", "C");
		s.addStudent("Arun", "A");
		s.addStudent("Arijit", "A");
		s.sortByGrade();
		s.displayAll();
		s.removeDuplicates();
	}
}
