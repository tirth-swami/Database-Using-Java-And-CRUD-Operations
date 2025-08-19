package javadatabase;

public class Student {
	String name ;
	int age;
	int year;
	String degree;
	final String college = "FTC";
	char gender;
	String bloodgrp;
	int marks;
	int roll;
	
	public Student() {
		
	}
	public Student(String name,int age,int year,String degree,char gender,String bloodgrp,int marks,int roll)
	{
		this.name = name ;
		this.age = age;
		this.year = year;
		this.degree = degree;
		this.gender = gender;
		this.bloodgrp = bloodgrp;
		this.marks = marks;
		this.roll = roll;
//		System.out.println("Student db created.....");
		
	}
	@Override
	public String toString() {
		return " [name=" + name + ", age=" + age + ", year=" + year + ", degree=" + degree + ", college="
				+ college + ", gender=" + gender + ", bloodgrp=" + bloodgrp + ", marks=" + marks + ", roll=" + roll
				+ "]";
	}
	public void displayStudent() {
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Year :"+year);
		System.out.println("Degree :"+degree);
		System.out.println("Gender :"+gender);
		System.out.println("BloodGroup :"+bloodgrp);
		System.out.println("RollNo :"+roll);
		System.out.println("Marks :"+marks);
		System.out.println("-----------------------");
	}
	 
	

}
