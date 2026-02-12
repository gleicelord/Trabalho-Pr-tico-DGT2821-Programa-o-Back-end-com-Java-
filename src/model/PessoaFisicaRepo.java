package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaFisicaRepo {
    private List<PessoaFisica> pessoas;

    public PessoaFisicaRepo() {
        pessoas = new ArrayList<>();
    }

    // Inserir
    public void inserir(PessoaFisica pf) {
        pessoas.add(pf);
    }

    // Alterar
    public void alterar(PessoaFisica pf) {
        for (int i = 0; i < pessoas.size(); i++) {
            if (pessoas.get(i).getId() == pf.getId()) {
                pessoas.set(i, pf);
                return;
            }
        }
        System.out.println("Pessoa não encontrada!");
    }

    // Excluir
    public void excluir(int id) {
        pessoas.removeIf(p -> p.getId() == id);
    }

    // Obter por ID
    public PessoaFisica obter(int id) {
        for (PessoaFisica pf : pessoas) {
            if (pf.getId() == id) {
                return pf;
            }
        }
        return null;
    }

    // Obter todos
    public List<PessoaFisica> obterTodos() {
        return pessoas;
    }

    // Persistir (salvar no arquivo)
    public void persistir(String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(pessoas);
        }
    }

    // Recuperar (ler do arquivo)
    @SuppressWarnings("unchecked")
    public void recuperar(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            pessoas = (List<PessoaFisica>) ois.readObject();
        }
    }
}
