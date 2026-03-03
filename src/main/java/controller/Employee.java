package controller;

//Simple POJO to represent an employee

public class Employee {
private int eid;
private String ename;
private String desg;
private double sal;

public Employee(int eid, String ename, String desg, double sal) {

this.eid = eid;

this.ename = ename;

this.desg = desg;

this.sal = sal;

}

public int getEid() { return eid; }

public String getEname() { return ename; }

public String getDesg() { return desg; }

public double getSal() { return sal; }

}

