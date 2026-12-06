package com.cloneMethod;

public class Test_ShallowClonning {
	
	public static void main(String[] args) {
		
		Address_ShallowClonning address = new Address_ShallowClonning();
		address.setAid(105);
		
		Student_ShallowClonning student = new Student_ShallowClonning();
		student.setSid(101);
		student.setAddress(address);
		
		try {
			
			System.out.println("Before Cloning");
			
			System.out.println(student.getAddress().getAid());
			
			Student_ShallowClonning stdCopy = (Student_ShallowClonning) student.clone();
			
			stdCopy.getAddress().setAid(109);
			
			System.out.println("After Clone");
			
			System.out.println(student.getAddress().getAid() + " " + stdCopy.getAddress().getAid());
			
		} catch (CloneNotSupportedException e) {
			
			e.printStackTrace();
		}
		
	}

}
