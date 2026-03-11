package org.example;

import org.example.Strategy.Comportamento;
import org.example.Strategy.Frente;
import org.example.Strategy.Lado;
import org.example.Strategy.Robo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){

//    Strategy

        Comportamento frente = new Frente();
        Comportamento lado = new Lado();

        Robo robo = new Robo();

        robo.setStrategy(frente);

        robo.mover();

        robo.setStrategy(lado);

        robo.mover();
    }
}