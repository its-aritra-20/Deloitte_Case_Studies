package student_enrollment_system;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Course {
	private String courseName;
	private String courseId;
	Set<Student> courseRegistry=new LinkedHashSet<Student>();
	public Course(String courseName, String courseId) {
		super();
		this.courseName = courseName;
		this.courseId = courseId;
	}
	public void enrollStudent(Student s) {
		if(courseRegistry.add(s)) {
			s.addCourses(this);
			System.out.println(s.getName()+" "+s.getEnrollmentNo()+" is added to course :"+getCourseName());
		}
		else {
			System.out.println("Duplicates Student found in this course :"+courseName);
		}
	}
	public void displayEnrolledStudent() {
		Iterator<Student>i=courseRegistry.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		for(Student s:courseRegistry) {
			System.out.println(s.getName()+" "+s.getEnrollmentNo()+" -> "+getCourseName());
		}
	}
	public void isEnrolled(Student s) {
		if(courseRegistry.contains(s)) {
			System.out.println(s.getName()+" "+s.getEnrollmentNo()+" is enrolled to course :"+getCourseName());
		}
		else {
			System.out.println(s.getName()+" "+s.getEnrollmentNo()+" is not enrolled to course :"+getCourseName());
		}
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	
	
	
}
