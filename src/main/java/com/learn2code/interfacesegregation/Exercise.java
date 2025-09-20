package com.learn2code.interfacesegregation;

public class Exercise {
    public static void main(String[] args) {
        Worker worker = new Worker();
        worker.salary();

        Manager manager = new Manager();
        manager.salary();
        manager.addBonus();
        manager.train();
        manager.hire();

        CEO ceo = new CEO();
        ceo.salary();
        ceo.makeDecisions();
        ceo.addStocks();
        ceo.addBonus();

    }
}
