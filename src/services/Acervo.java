package services;

import entities.Livro;
import java.util.HashMap;

public class Acervo {

    private HashMap<String, Livro> livros = new HashMap<>();
    private int proximoId = 1;

    public boolean adicionarLivro(String titulo, String autor) {
        String chave = titulo.toLowerCase();

        if (livros.containsKey(chave)) {
            System.out.println("Já existe um livro cadastrado com esse título.");
            return false;
        }

        Livro novoLivro = new Livro(proximoId, titulo, autor);
        proximoId++;

        livros.put(chave, novoLivro);
        System.out.println("Livro adicionado com sucesso!");
        return true;
    }

    public Livro buscarPorTitulo(String titulo) {
        return livros.get(titulo.toLowerCase());
    }

    public boolean excluirLivro(String titulo) {
        Livro livro = buscarPorTitulo(titulo);

        if (livro == null) {
            System.out.println("Operação falhou: título não encontrado.");
            return false;
        }

        if (!livro.isDisponivel()) {
            System.out.println("Não é possível excluir: o livro está emprestado no momento.");
            return false;
        }

        livros.remove(titulo.toLowerCase());
        System.out.println("Livro excluído com sucesso!");
        return true;
    }

    public void listarTodos() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (Livro livro : livros.values()) {
            System.out.println(livro);
        }
    }

    public void listarDisponiveis() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        boolean achou = false;
        for (Livro livro : livros.values()) {
            if (livro.isDisponivel()) {
                System.out.println(livro);
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    public void listarPorAutor(String autor) {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        boolean achou = false;
        for (Livro livro : livros.values()) {
            if (livro.getAutor().equalsIgnoreCase(autor)) {
                System.out.println(livro);
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nenhum livro encontrado para esse autor.");
        }
    }
}