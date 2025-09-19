package com.codegnan.methods;

public class Human {
	
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	
	public static void main(String[] args) {
		Human human1=new Human();
		human1.setName("malli");
		human1.setAge(21);
		System.out.println("name:"+human1.getName()+"Age:"+human1.getAge());
	}

}
