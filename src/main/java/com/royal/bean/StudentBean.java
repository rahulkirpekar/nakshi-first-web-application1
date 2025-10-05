package com.royal.bean;

public class StudentBean 
{
	private int rno;
	private String fullName ;
	private String email    ;
	private String dob      ;
	private String gender   ;
	private String course[] ;
	private String phone;    
	
	public StudentBean() {
	}
	public StudentBean(String fullName, String email, String dob, String gender, String[] course,
			String phone) 
	{
		this.fullName = fullName;
		this.email = email;
		this.dob = dob;
		this.gender = gender;
		this.course = course;
		this.phone = phone;
	}
	public StudentBean(int rno, String fullName, String email, String dob, String gender, String[] course,
			String phone) {
		this.rno = rno;
		this.fullName = fullName;
		this.email = email;
		this.dob = dob;
		this.gender = gender;
		this.course = course;
		this.phone = phone;
	}
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String[] getCourse() {
		return course;
	}
	public void setCourse(String[] course) {
		this.course = course;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
}
