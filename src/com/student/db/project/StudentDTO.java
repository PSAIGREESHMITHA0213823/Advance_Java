package com.student.db.project;

public class StudentDTO {
	private long id;
	private String name;
	private double englishmarks;
	private double mathsmarks;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getEnglishmarks() {
		return englishmarks;
	}
	public void setEnglishmarks(double englishmarks) {
		this.englishmarks = englishmarks;
	}
	public double getMathsmarks() {
		return mathsmarks;
	}
	public void setMathsmarks(double mathsmarks) {
		this.mathsmarks = mathsmarks;
	}
	public StudentDTO(long id2, String name, double english, double math) {
		super();
		this.id = id2;
		this.name = name;
		this.englishmarks = english;
		this.mathsmarks = math;
	}
	@Override
	public String toString() {
		return "StudentDTO [id=" + id + ", name=" + name + ", englishmarks=" + englishmarks + ", mathsmarks="
				+ mathsmarks + "]";
	}
	

}
