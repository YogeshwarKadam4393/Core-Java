package com.cloneMethod;

public class Student_ShallowClonning implements Cloneable{
	
	int sid;
	
	Address_ShallowClonning address;

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public Address_ShallowClonning getAddress() {
		return address;
	}

	public void setAddress(Address_ShallowClonning address) {
		this.address = address;
	}
	
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
