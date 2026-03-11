package org.example.Strategy;

public class Lado implements Comportamento{
    @Override
    public void mover() {
        System.out.println("indo ao lado");
    }
}
