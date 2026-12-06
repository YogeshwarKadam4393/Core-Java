package com.cloneMethod;

public class Student_DeepClonning implements Cloneable {

    int sid;
    Address_DeepClonning address;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public Address_DeepClonning getAddress() {
        return address;
    }

    public void setAddress(Address_DeepClonning address) {
        this.address = address;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {

        Student_DeepClonning std =
                (Student_DeepClonning) super.clone();

        std.address = (Address_DeepClonning) address.clone();

        return std;
    }
}