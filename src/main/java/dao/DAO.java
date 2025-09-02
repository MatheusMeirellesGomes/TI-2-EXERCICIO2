package dao;

import java.sql.*;
import java.security.*;
import java.nio.charset.StandardCharsets;

public class DAO {
    protected Connection conexao;

    public boolean conectar() {
        try {
            String url = "jdbc:postgresql://localhost:5432/postgres"; // ajuste se necessário
            String usuario = "postgres"; // seu usuário do PG
            String senha = "1234"; // sua senha do PG
            conexao = DriverManager.getConnection(url, usuario, senha);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean close() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // Método utilitário para converter senha em MD5
    public static String toMD5(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(senha.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
