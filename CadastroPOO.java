package cadastropoo;

import java.io.IOException;
import java.util.Scanner;
import model.*;

public class CadastroPOO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
        String opcao;

        do {
            System.out.println("================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("================================");
            
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1" -> {
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = scanner.nextLine().toUpperCase();
                    
                    if (tipo.equals("F")) {
                        System.out.println("Digite o id da pessoa:");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Insira os dados...");
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("CPF: ");
                        String cpf = scanner.nextLine();
                        System.out.print("Idade: ");
                        int idade = Integer.parseInt(scanner.nextLine());
                        repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
                    } else if (tipo.equals("J")) {
                        System.out.println("Digite o id da pessoa:");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Insira os dados...");
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("CNPJ: ");
                        String cnpj = scanner.nextLine();
                        repoJuridica.inserir(new PessoaJuridica(id, nome, cnpj));
                    }
                }

                case "2" -> {
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = scanner.nextLine().toUpperCase();
                    System.out.println("Digite o id da pessoa:");
                    int idAlt = Integer.parseInt(scanner.nextLine());
                    if (tipo.equals("F")) {
                        PessoaFisica pf = repoFisica.obter(idAlt);
                        if (pf != null) {
                            System.out.println("Dados atuais:");
                            pf.exibir();
                            System.out.println("Insira os novos dados...");
                            System.out.print("Nome: "); pf.setNome(scanner.nextLine());
                            System.out.print("CPF: "); pf.setCpf(scanner.nextLine());
                            System.out.print("Idade: "); pf.setIdade(Integer.parseInt(scanner.nextLine()));
                        }
                    } else if (tipo.equals("J")) {
                        PessoaJuridica pj = repoJuridica.obter(idAlt);
                        if (pj != null) {
                            System.out.println("Dados atuais:");
                            pj.exibir();
                            System.out.println("Insira os novos dados...");
                            System.out.print("Nome: "); pj.setNome(scanner.nextLine());
                            System.out.print("CNPJ: "); pj.setCnpj(scanner.nextLine());
                        }
                    }
                }

                case "3" -> {
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = scanner.nextLine().toUpperCase();
                    System.out.println("Digite o id da pessoa:");
                    int idExc = Integer.parseInt(scanner.nextLine());
                    if (tipo.equals("F")) repoFisica.excluir(idExc);
                    else repoJuridica.excluir(idExc);
                }

                case "4" -> {
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = scanner.nextLine().toUpperCase();
                    System.out.println("Digite o id da pessoa:");
                    int idObt = Integer.parseInt(scanner.nextLine());
                    if (tipo.equals("F")) {
                        PessoaFisica pf = repoFisica.obter(idObt);
                        if (pf != null) pf.exibir();
                    } else {
                        PessoaJuridica pj = repoJuridica.obter(idObt);
                        if (pj != null) pj.exibir();
                    }
                }

                case "5" -> {
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = scanner.nextLine().toUpperCase();
                    if (tipo.equals("F")) {
                        for (PessoaFisica p : repoFisica.obterTodos()) p.exibir();
                    } else {
                        for (PessoaJuridica p : repoJuridica.obterTodos()) p.exibir();
                    }
                }

                case "6" -> {
                    System.out.print("Digite o prefixo do arquivo: ");
                    String prefixoS = scanner.nextLine();
                    try {
                        repoFisica.persistir(prefixoS + ".fisica.bin");
                        repoJuridica.persistir(prefixoS + ".juridica.bin");
                        System.out.println("Dados persistidos.");
                    } catch (IOException e) {
                        System.out.println("Erro ao salvar: " + e.getMessage());
                    }
                }

                case "7" -> {
                    System.out.print("Digite o prefixo do arquivo: ");
                    String prefixoR = scanner.nextLine();
                    try {
                        repoFisica.recuperar(prefixoR + ".fisica.bin");
                        repoJuridica.recuperar(prefixoR + ".juridica.bin");
                        System.out.println("Dados recuperados.");
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Erro ao recuperar: " + e.getMessage());
                    }
                }
            }
        } while (!opcao.equals("0"));
        
        System.out.println("Finalizando programa...");
    }
}