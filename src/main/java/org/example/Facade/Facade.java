package org.example.Facade;

public class Facade {

    public void MigrarCliente(String name, String cep){
        String cidade = SistemaCep.getInstance().retornarCidade(cep);
        String estado = SistemaCep.getInstance().retornarEstado(cep);

        SistemaCrm.gravarCliente(name, cep, cidade, estado);
    }
}
