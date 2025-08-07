package org.example.models;

import java.time.LocalDate;

public class AluguelDevolucao extends Aluguel{

    private String tituloFilme;
    private String clienteNome;

    public AluguelDevolucao(int idAluguel, LocalDate aluguel, String tituloFilme, String clienteNome) {
        super(idAluguel, aluguel);
        this.tituloFilme = tituloFilme;
        this.clienteNome = clienteNome;
    }

    public String getTituloFilme() {
        return tituloFilme;
    }

    public void setTituloFilme(String tituloFilme) {
        this.tituloFilme = tituloFilme;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }
}
