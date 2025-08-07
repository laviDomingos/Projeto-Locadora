package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;
import org.example.models.Cliente;
import org.example.models.Filme;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner LEIA = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {

        boolean sair = false;

        System.out.println("=======| MENU |=======");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Cadastrar Filme");
        System.out.println("3. Realizar Aluguel");
        System.out.println("4. Devolver Filme");
        System.out.println("5. Listar todos os Clientes");
        System.out.println("6. Listar todos os Filmes");
        System.out.println("7. Listar todos os Aluguéis");
        System.out.println("0. Sair");
        System.out.println("Digite a opção: ");
        int opcao = LEIA.nextInt();
        LEIA.nextLine();

        switch (opcao) {
            case 1:  {
                cadastrarCliente();
                break;
            }
            case 2: {
                cadastrarFilme();
                break;
            }
            case 3: {
                alugarFilme();
                break;
            }
            case 4: {
                devolverFilme();
                break;
            }
            case 5: {
                listarTodosClientes();
                break;
            }
            case 6: {
                listarTodosFilmes();
                break;
            }
            case 7: {
//                listarTodosAlugueis();
            }
            case 0: {
                sair = true;
                System.out.println("Saindo do sistema...");
                break;
            }
        }

        if(!sair) {
            inicio();
        }
    }

    public static void cadastrarCliente() {

        System.out.println("Digite o nome do cliente: ");
        String nome = LEIA.nextLine();

        System.out.println("Digite o E-mail do cliente: ");
        String email = LEIA.nextLine();

        Cliente cliente = new Cliente(nome, email);
        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliente(cliente);
    }

    public static void cadastrarFilme() {

        System.out.println("Digite o título do filme: ");
        String titulo = LEIA.nextLine();

        System.out.println("Digite o gênero do filme: ");
        String genero = LEIA.nextLine();

        System.out.println("Digite o ano de lançamento: ");
        int anoLancamento = LEIA.nextInt();

        Filme filme = new Filme(titulo, genero, anoLancamento);
        FilmeDAO dao = new FilmeDAO();
        dao.cadastrarFilme(filme);
    }

    public static void alugarFilme() {

        ClienteDAO clienteDao = new ClienteDAO();
        List<Cliente> clientes = clienteDao.listarClientes();

        for(Cliente cliente : clientes) {
            System.out.println("ID: " + cliente.getId()
            + "\nNOME: " + cliente.getNome()
            + "\nE-MAIL: " + cliente.getEmail());
        }

        System.out.println("Digite o ID do cliente que irá fazer a locação: ");
        int idCliente = LEIA.nextInt();
        LEIA.nextLine();

        FilmeDAO filmeDao = new FilmeDAO();
        List<Filme> filmes = filmeDao.listarFilmes();

        for(Filme filme : filmes) {
            System.out.println("ID: " + filme.getId()
            + "\nTÍTULO: " + filme.getTitulo()
            + "\nGÊNERO: " + filme.getGenero());
        }

        System.out.println("Digite o ID do filme que será alugado: ");
        int idFilme = LEIA.nextInt();
        LEIA.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(idFilme, idCliente, data,null);
        AluguelDAO aluguelDAO = new AluguelDAO();
        aluguelDAO.cadastrarAluguel(aluguel);
    }

    public static void devolverFilme() {

        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.listarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes) {
            System.out.println("ID Aluguel: " + devolucao.getId()
                + "\nTÍTULO DO FILME: " + devolucao.getTituloFilme()
                + "\nCLIENTE: " + devolucao.getClienteNome()
                + "\nDATA DA LOCAÇÃO: " + devolucao.getAluguel());
        }

        System.out.println("Digite o ID do Aluguel que deseja devolver: ");

        int idAluguel = LEIA.nextInt();
        LEIA.nextLine();

        aluguelDAO.registroDevolucao(idAluguel);

    }

    public static void listarTodosClientes() {

        List<Cliente> clientes = ClienteDAO.listarClientes();

        System.out.println("====| LISTA DE TODOS OS CLIENTES |====");

        for (Cliente cliente : clientes) {
            System.out.println("ID: " + cliente.getId()
            + "\nNOME: " + cliente.getNome()
            + "\nEMAIL: " + cliente.getEmail());
        }
    }

    private static void listarTodosFilmes() {

        List<Filme> filmes = FilmeDAO.listarFilmes();

        System.out.println("====| LISTA DE TODOS OS FILMES |====");

        for(Filme filme : filmes) {
            System.out.println("ID: " + filme.getId()
            + "\nTÍTULO: " + filme.getTitulo()
            + "\nGÊNERO: " + filme.getGenero()
            + "\nANO DE LANÇAMENTO: " + filme.getAnoLancamento());
        }
    }

//    public static void listarTodosAlugueis() {
//
//        List<Aluguel> alugueis = AluguelDAO.listarTodosAlugueis() {
//
//        System.out.println("====| LISTA DE TODOS OS ALUGUEIS |====");
//
//        for(Aluguel aluguel : alugueis) {
//            System.out.println("");
//
//
//        }
//    }
//
//    }
}