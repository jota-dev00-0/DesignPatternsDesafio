package org.example.Strategy;

public class Frente implements Comportamento{
    @Override
    public void mover() {
        System.out.println("indo a frente");
    }
}
