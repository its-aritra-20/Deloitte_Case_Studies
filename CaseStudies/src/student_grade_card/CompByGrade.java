package student_grade_card;

import java.util.Comparator;

public class CompByGrade implements Comparator{
	public int compare(Object o1,Object o2) {
		Student s1=(Student)o1;
		Student s2=(Student)o2;
		return s1.getGrade().compareTo(s2.getGrade());
	}
}
