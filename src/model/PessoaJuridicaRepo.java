package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaJuridicaRepo {
    private List<PessoaJuridica> pessoas;

    public PessoaJuridicaRepo() {
        pessoas = new ArrayList<>();
    }

    // Inserir
    public void inserir(PessoaJuridica pj) {
        pessoas.add(pj);
    }

    // Alterar
    public void alterar(PessoaJuridica pj) {
        for (int i = 0; i < pessoas.size(); i++) {
            if (pessoas.get(i).getId() == pj.getId()) {
                pessoas.set(i, pj);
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
    public PessoaJuridica obter(int id) {
        for (PessoaJuridica pj : pessoas) {
            if (pj.getId() == id) {
                return pj;
            }
        }
        return null;
    }

    // Obter todos
    public List<PessoaJuridica> obterTodos() {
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
            pessoas = (List<PessoaJuridica>) ois.readObject();
        }
    }
}
