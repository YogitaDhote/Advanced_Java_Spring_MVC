package com.cdac;

public class Student {
	private int sid;
	private String name;
	private String email;
	private String course;
	public Student(int sid, String name, String email, String course) {
		super();
		this.sid = sid;
		this.name = name;
		this.email = email;
		this.course = course;
	}
	public Student() {
		super();
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	
}
