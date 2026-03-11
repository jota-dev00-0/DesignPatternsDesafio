package org.example.Facade;

public class SistemaCep {
    private static SistemaCep instancia = new SistemaCep();

    private SistemaCep(){}

    public static SistemaCep getInstance(){
        if (instancia == null){
            instancia = new SistemaCep();
        }
        return this.instancia;
    }

    public String retornarCidade(String cep){
        return "Rio de Janeiro";
    }

    public String retornarEstado(String cep){
        return "RJ";
    }
}
