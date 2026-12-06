package com.cloneMethod;

public class Address_DeepClonning implements Cloneable{
	
	int aid;

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException {
	    return super.clone();
	}
	
	

}
