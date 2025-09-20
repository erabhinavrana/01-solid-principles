package com.learn2code.openclosed;

public class Exercise {
    public static void main(String[] args) {
        SorterProcessor sorterProcessor = new SorterProcessor();
        sorterProcessor.process(new MergeSort());
        sorterProcessor.process(new SelectionSort());
        sorterProcessor.process(new InsertionSort());
    }
}
