package com.cloneMethod;

public class Test_DeepClonning {

	public static void main(String[] args) {

		Address_DeepClonning address = new Address_DeepClonning();
		address.setAid(105);

		Student_DeepClonning student = new Student_DeepClonning();
		student.setSid(101);
		student.setAddress(address);

		try {

			System.out.println("Before Cloning");
			System.out.println(student.getAddress().getAid());

			// Creating Deep Copy
			Student_DeepClonning stdCopy = (Student_DeepClonning) student.clone();

			// Modifying copied Address
			stdCopy.getAddress().setAid(109);

			System.out.println("After Deep Cloning");

			System.out.println(student.getAddress().getAid() + " " + stdCopy.getAddress().getAid());

		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
	}
}