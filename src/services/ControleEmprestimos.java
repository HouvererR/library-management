package services;

import entities.Livro;
import java.util.ArrayList;
import java.util.HashMap;

public class ControleEmprestimos {

    private Acervo acervo;
    private HashMap<String, ArrayList<Livro>> emprestimosPorUsuario = new HashMap<>();

    public ControleEmprestimos(Acervo acervo) {
        this.acervo = acervo;
    }

    public void realizarEmprestimo(String titulo, String nomeUsuario) {
        Livro livro = acervo.buscarPorTitulo(titulo);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (!livro.isDisponivel()) {
            System.out.println("Esse livro já está emprestado para " + livro.getLocatario() + ".");
            return;
        }

        String chaveUsuario = nomeUsuario.toLowerCase();
        ArrayList<Livro> livrosDoUsuario = emprestimosPorUsuario.get(chaveUsuario);

        if (livrosDoUsuario == null) {
            livrosDoUsuario = new ArrayList<>();
        }

        if (livrosDoUsuario.size() >= 3) {
            System.out.println("Operação falhou: Usuário atingiu o limite de 3 livros.");
            return;
        }

        livro.setDisponivel(false);
        livro.setLocatario(nomeUsuario);
        livro.setPrazoDias(7);

        livrosDoUsuario.add(livro);
        emprestimosPorUsuario.put(chaveUsuario, livrosDoUsuario);

        System.out.println("Empréstimo realizado com sucesso para " + nomeUsuario + "!");
    }

    public void realizarDevolucao(String titulo, int diasPassados) {
        Livro livro = acervo.buscarPorTitulo(titulo);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (livro.isDisponivel()) {
            System.out.println("Esse livro não está emprestado.");
            return;
        }

        double multa = 0;
        if (diasPassados > livro.getPrazoDias()) {
            int diasAtraso = diasPassados - livro.getPrazoDias();
            multa = diasAtraso * 2.00;
        }

        String locatario = livro.getLocatario();
        if (locatario != null) {
            ArrayList<Livro> livrosDoUsuario = emprestimosPorUsuario.get(locatario.toLowerCase());
            if (livrosDoUsuario != null) {
                livrosDoUsuario.remove(livro);
            }
        }

        livro.setDisponivel(true);
        livro.setLocatario(null);
        livro.setPrazoDias(0);

        if (multa > 0) {
            System.out.printf("Livro devolvido com sucesso! Multa por atraso: R$ %.2f%n", multa);
        } else {
            System.out.println("Livro devolvido com sucesso!");
        }
    }
}
