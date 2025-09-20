package com.learn2code.interfacesegregation;

public class Worker implements IEmployee {
    @Override
    public void salary() {
        System.out.println("Worker got the Salary");
    }
}
