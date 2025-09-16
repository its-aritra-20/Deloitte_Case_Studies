package student_grade_card;

import java.util.Objects;

public class Student {
	private String name;
	private String grade;
	public Student(String name, String grade) {
		super();
		this.name = name;
		this.grade = grade;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(grade, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(grade, other.grade) && Objects.equals(name, other.name);
	}
	public String toString() {
		return "Name: "+getName()+" Grade: "+getGrade();
	}
	
}
