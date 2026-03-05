package klu.Skill4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	 @Value("1")
	 int id;
	 @Value("Vishali")
	 String name;
	 @Value("2")
	 int year;
	 @Value("CSE")
	 String Course;
	 
	 
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public int getYear() {
		 return year;
	 }
	 public void setYear(int year) {
		 this.year = year;
	 }
	 public String getCourse() {
		 return Course;
	 }
	 public void setCourse(String course) {
		 Course = course;
	 }
     
}
