import java.io.IOException;
import model.*;
import java.util.Scanner;

public class CadastroPOO {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
            PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
            
            int opcao;
            do {
                System.out.println("1 - Incluir");
                System.out.println("2 - Alterar");
                System.out.println("3 - Excluir");
                System.out.println("4 - Exibir por ID");
                System.out.println("5 - Exibir todos");
                System.out.println("6 - Salvar dados");
                System.out.println("7 - Recuperar dados");
                System.out.println("0 - Sair");
                
                opcao = sc.nextInt();
                sc.nextLine(); // consumir \n
                
                switch (opcao) {
                    case 1 -> {
                        // Incluir
                        System.out.print("Tipo (F - Física / J - Jurídica): ");
                        String tipoIncluir = sc.nextLine().toUpperCase();
                    switch (tipoIncluir) {
                        case "F" ->                             {
                                System.out.print("ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Nome: ");
                                String nome = sc.nextLine();
                                System.out.print("CPF: ");
                                String cpf = sc.nextLine();
                                System.out.print("Idade: ");
                                int idade = sc.nextInt();
                                sc.nextLine();
                                repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
                                System.out.println("Pessoa Física incluída!");
                            }
                        case "J" ->                             {
                                System.out.print("ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Nome: ");
                                String nome = sc.nextLine();
                                System.out.print("CNPJ: ");
                                String cnpj = sc.nextLine();
                                repoJuridica.inserir(new PessoaJuridica(id, nome, cnpj));
                                System.out.println("Pessoa Jurídica incluída!");
                            }
                        default -> System.out.println("Tipo inválido!");
                    }
                    }
                        
                    case 2 -> {
                        // Alterar
                        System.out.print("Tipo (F - Física / J - Jurídica): ");
                        String tipoAlterar = sc.nextLine().toUpperCase();
                    switch (tipoAlterar) {
                        case "F" ->                             {
                                System.out.print("ID a alterar: ");
                                int idAlt = sc.nextInt();
                                sc.nextLine();
                                PessoaFisica pf = repoFisica.obter(idAlt);
                                if (pf != null) {
                                    System.out.println("Dados atuais:");
                                    pf.exibir();
                                    System.out.print("Novo nome: "); String nome = sc.nextLine();
                                    System.out.print("Novo CPF: "); String cpf = sc.nextLine();
                                    System.out.print("Nova idade: "); int idade = sc.nextInt(); sc.nextLine();
                                    pf.setNome(nome); pf.setCpf(cpf); pf.setIdade(idade);
                                    repoFisica.alterar(pf);
                                    System.out.println("Pessoa Física alterada!");
                                } else System.out.println("Pessoa não encontrada!");
                            }
                        case "J" ->                             {
                                System.out.print("ID a alterar: ");
                                int idAlt = sc.nextInt();
                                sc.nextLine();
                                PessoaJuridica pj = repoJuridica.obter(idAlt);
                                if (pj != null) {
                                    System.out.println("Dados atuais:");
                                    pj.exibir();
                                    System.out.print("Novo nome: "); String nome = sc.nextLine();
                                    System.out.print("Novo CNPJ: "); String cnpj = sc.nextLine();
                                    pj.setNome(nome); pj.setCnpj(cnpj);
                                    repoJuridica.alterar(pj);
                                    System.out.println("Pessoa Jurídica alterada!");
                                } else System.out.println("Pessoa não encontrada!");
                            }
                        default -> System.out.println("Tipo inválido!");
                    }
                    }
                        
                    case 3 -> {
                        // Excluir
                        System.out.print("Tipo (F - Física / J - Jurídica): ");
                        String tipoExcluir = sc.nextLine().toUpperCase();
                        System.out.print("ID a excluir: "); int idExc = sc.nextInt(); sc.nextLine();
                    switch (tipoExcluir) {
                        case "F" -> {
                            repoFisica.excluir(idExc);
                            System.out.println("Pessoa Física excluída!");
                        }
                        case "J" -> {
                            repoJuridica.excluir(idExc);
                            System.out.println("Pessoa Jurídica excluída!");
                        }
                        default -> System.out.println("Tipo inválido!");
                    }
                    }
                        
                    case 4 -> {
                        // Exibir por ID
                        System.out.print("Tipo (F - Física / J - Jurídica): ");
                        String tipoObter = sc.nextLine().toUpperCase();
                        System.out.print("ID: "); int idObter = sc.nextInt(); sc.nextLine();
                    switch (tipoObter) {
                        case "F" -> {
                            PessoaFisica pf = repoFisica.obter(idObter);
                            if (pf != null) pf.exibir();
                            else System.out.println("Pessoa não encontrada!");
                        }
                        case "J" -> {
                            PessoaJuridica pj = repoJuridica.obter(idObter);
                            if (pj != null) pj.exibir();
                            else System.out.println("Pessoa não encontrada!");
                        }
                        default -> System.out.println("Tipo inválido!");
                    }
                    }
                        
                    case 5 -> {
                        // Exibir todos
                        System.out.print("Tipo (F - Física / J - Jurídica): ");
                        String tipoTodos = sc.nextLine().toUpperCase();
                    switch (tipoTodos) {
                        case "F" -> {
                            for (PessoaFisica pf : repoFisica.obterTodos()) pf.exibir();
                        }
                        case "J" -> {
                            for (PessoaJuridica pj : repoJuridica.obterTodos()) pj.exibir();
                        }
                        default -> System.out.println("Tipo inválido!");
                    }
                    }
                        
                    case 6 -> {
                        // Salvar dados
                        System.out.print("Prefixo do arquivo: "); String prefixo = sc.nextLine();
                        try {
                            repoFisica.persistir(prefixo + ".fisica.bin");
                            repoJuridica.persistir(prefixo + ".juridica.bin");
                            System.out.println("Dados salvos com sucesso!");
                        } catch (IOException e) { System.out.println("Erro ao salvar: " + e.getMessage()); }
                    }
                        
                    case 7 -> {
                        // Recuperar dados
                        System.out.print("Prefixo do arquivo: "); String prefixoRec = sc.nextLine();
                        try {
                            repoFisica.recuperar(prefixoRec + ".fisica.bin");
                            repoJuridica.recuperar(prefixoRec + ".juridica.bin");
                            System.out.println("Dados recuperados com sucesso!");
                        } catch (IOException | ClassNotFoundException e) { System.out.println("Erro ao recuperar: " + e.getMessage()); }
                    }
                        
                    case 0 -> System.out.println("Encerrando o sistema...");
                        
                    default -> System.out.println("Opção inválida!");
                }
                
            } while (opcao != 0);
        }
    }
}
