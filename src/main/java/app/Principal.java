package app;

import java.util.List;
import java.util.Scanner;

import dao.UsuarioDAO;
import model.Usuario;

public class Principal {

    public static void main(String[] args) {
        UsuarioDAO usuarioDAO = new UsuarioDAO(); // o construtor já chama conectar() na versão que te enviei

        try (Scanner sc = new Scanner(System.in)) {
            int opcao = 0;

            while (opcao != 5) {
                System.out.println("\n===== MENU =====");
                System.out.println("1 - Listar usuários (por código)");
                System.out.println("2 - Inserir usuário");
                System.out.println("3 - Atualizar usuário");
                System.out.println("4 - Excluir usuário");
                System.out.println("5 - Sair");
                System.out.print("Escolha uma opção: ");

                String linha = sc.nextLine();
                try {
                    opcao = Integer.parseInt(linha.trim());
                } catch (NumberFormatException e) {
                    opcao = 0;
                }

                switch (opcao) {
                    case 1:
                        List<Usuario> usuarios = usuarioDAO.getOrderByCodigo();
                        System.out.println("\n--- Usuários cadastrados ---");
                        if (usuarios.isEmpty()) {
                            System.out.println("Nenhum usuário encontrado.");
                        } else {
                            for (Usuario u : usuarios) {
                                System.out.println(u);
                            }
                        }
                        break;

                    case 2:
                        try {
                            System.out.print("Código (inteiro): ");
                            int codigo = Integer.parseInt(sc.nextLine().trim());

                            System.out.print("Login: ");
                            String login = sc.nextLine().trim();

                            System.out.print("Senha: ");
                            String senha = sc.nextLine();

                            System.out.print("Sexo (M/F): ");
                            String sexoStr = sc.nextLine().trim();
                            char sexo = (sexoStr.isEmpty() ? '*' : sexoStr.charAt(0));

                            Usuario novo = new Usuario(codigo, login, senha, sexo);
                            if (usuarioDAO.insert(novo)) {
                                System.out.println("Usuário inserido com sucesso!");
                            } else {
                                System.out.println("Erro ao inserir usuário.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Código inválido. Operação cancelada.");
                        }
                        break;

                    case 3:
                        try {
                            System.out.print("Digite o código do usuário a atualizar: ");
                            int codUpdate = Integer.parseInt(sc.nextLine().trim());

                            Usuario existente = findByCodigo(usuarioDAO, codUpdate);
                            if (existente == null) {
                                System.out.println("Usuário não encontrado.");
                                break;
                            }

                            System.out.print("Novo login (enter = manter '" + existente.getLogin() + "'): ");
                            String novoLogin = sc.nextLine();
                            if (!novoLogin.isEmpty()) existente.setLogin(novoLogin);

                            System.out.print("Nova senha (enter = manter): ");
                            String novaSenha = sc.nextLine();
                            if (!novaSenha.isEmpty()) existente.setSenha(novaSenha);

                            System.out.print("Novo sexo (enter = manter '" + existente.getSexo() + "'): ");
                            String novoSexo = sc.nextLine();
                            if (!novoSexo.isEmpty()) existente.setSexo(novoSexo.charAt(0));

                            if (usuarioDAO.update(existente)) {
                                System.out.println("Usuário atualizado com sucesso!");
                            } else {
                                System.out.println("Erro ao atualizar usuário.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Código inválido. Operação cancelada.");
                        }
                        break;

                    case 4:
                        try {
                            System.out.print("Digite o código do usuário a excluir: ");
                            int codDelete = Integer.parseInt(sc.nextLine().trim());
                            if (usuarioDAO.delete(codDelete)) {
                                System.out.println("Usuário excluído com sucesso!");
                            } else {
                                System.out.println("Erro ao excluir usuário (talvez não exista).");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Código inválido. Operação cancelada.");
                        }
                        break;

                    case 5:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida! Digite uma opção entre 1 e 5.");
                        break;
                }
            }
        } finally {
            // garante fechamento da conexão
            if (usuarioDAO != null) {
                usuarioDAO.close();
            }
        }
    }

    /**
     * Busca um usuário pelo código usando a listagem por código.
     * (Evita precisar de um método get(codigo) no DAO.)
     */
    private static Usuario findByCodigo(UsuarioDAO dao, int codigo) {
        List<Usuario> lista = dao.getOrderByCodigo();
        for (Usuario u : lista) {
            if (u.getCodigo() == codigo) {
                return u;
            }
        }
        return null;
    }
}
