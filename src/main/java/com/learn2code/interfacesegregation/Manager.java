package com.learn2code.interfacesegregation;

public class Manager implements IManagement, ISeniorManagement {

    @Override
    public void salary() {
        System.out.println("Manager got the Salary");
    }

    @Override
    public void hire() {
        System.out.println("Manager hired a new worker");
    }

    @Override
    public void train() {
        System.out.println("Manager trained a new worker");
    }

    @Override
    public void addBonus() {
        System.out.println("Manager added bonus to an worker");
    }
}
