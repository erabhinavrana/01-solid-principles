package com.learn2code.interfacesegregation;

public class CEO implements ISeniorManagement, IExecutive {
    @Override
    public void salary() {
        System.out.println("CEO got the Salary");
    }

    @Override
    public void makeDecisions() {
        System.out.println("CEO made the Decisions");
    }

    @Override
    public void addStocks() {
        System.out.println("CEO added stocks");
    }

    @Override
    public void addBonus() {
        System.out.println("CEO added bonus");
    }

}
