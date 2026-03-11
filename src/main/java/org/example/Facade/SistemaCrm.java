package org.example.Facade;

public class SistemaCrm {

    private SistemaCrm(){

    }

    public static void gravarCliente(String name, String cep, String cidadde, String estado){
        System.out.println("Cliente: " + name + "Cep: " + cep);
    }
}
