package com.company;

public class Mystery {
    public static void main(String[] args) {
        while(true) {
            Thread.onSpinWait();
        }
    }
}
