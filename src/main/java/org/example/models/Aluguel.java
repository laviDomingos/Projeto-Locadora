package org.example.models;

import java.time.LocalDate;

public class Aluguel {

    private int id;
    private int clienteId;
    private int filmeId;
    private LocalDate aluguel;
    private LocalDate dataDevolucao;

    public Aluguel(int id, int clienteId, int filmeId, LocalDate aluguel, LocalDate dataDevolucao) {
        this.id = id;
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.aluguel = aluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel(int clienteId, int filmeId, LocalDate aluguel, LocalDate dataDevolucao) {
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.aluguel = aluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel(int id, LocalDate aluguel) {
        this.id = id;
        this.aluguel = aluguel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(int filmeId) {
        this.filmeId = filmeId;
    }

    public LocalDate getAluguel() {
        return aluguel;
    }

    public void setAluguel(LocalDate aluguel) {
        this.aluguel = aluguel;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

}
