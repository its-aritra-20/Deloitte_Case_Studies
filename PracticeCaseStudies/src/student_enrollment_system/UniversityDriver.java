package student_enrollment_system;

public class UniversityDriver {
	public static void main(String[] args) {
		Course java=new Course("Java Foundation","100");
		Course python=new Course("Python Basics","200");
		Student aritra=new Student("12021002001144", "Aritra");
		Student aritr=new Student("12021002001144", "Aritr");
		Student arit=new Student("12021002001143", "Arit");
		java.enrollStudent(aritra);
		java.enrollStudent(aritr);
		java.enrollStudent(arit);
		java.isEnrolled(arit);
		java.displayEnrolledStudent();
		python.enrollStudent(aritra);
		python.displayEnrolledStudent();
		aritra.display();
		
		
	}
}
