package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Usuario;

public class UsuarioDAO extends DAO {
	
	public UsuarioDAO() {
		super();
		conectar();
	}

	public void finalize() {
		close();
	}
	
	// Inserir usuário
	public boolean insert(Usuario usuario) {
		boolean status = false;
		try {  
			String sql = "INSERT INTO usuario (codigo, login, senha, sexo) VALUES (?, ?, ?, ?)";
			PreparedStatement st = conexao.prepareStatement(sql);
			st.setInt(1, usuario.getCodigo());
			st.setString(2, usuario.getLogin());
			st.setString(3, usuario.getSenha());
			st.setString(4, String.valueOf(usuario.getSexo()));
			st.executeUpdate();
			st.close();
			status = true;
		} catch (SQLException e) {  
			System.err.println("Erro ao inserir: " + e.getMessage());
		}
		return status;
	}

	// Buscar usuário por código
	public Usuario get(int codigo) {
		Usuario usuario = null;
		try {
			String sql = "SELECT * FROM usuario WHERE codigo = ?";
			PreparedStatement st = conexao.prepareStatement(sql);
			st.setInt(1, codigo);
			ResultSet rs = st.executeQuery();	
	        if(rs.next()){            
	        	usuario = new Usuario(
	        		rs.getInt("codigo"), 
	        		rs.getString("login"), 
	        		rs.getString("senha"), 
	        		rs.getString("sexo").charAt(0)
	        	);
	        }
	        st.close();
		} catch (Exception e) {
			System.err.println("Erro ao buscar usuário: " + e.getMessage());
		}
		return usuario;
	}
	
	// Listar todos
	public List<Usuario> get() {
		return get("");
	}

	// Listar ordenados
	public List<Usuario> getOrderByCodigo() {
		return get("codigo");		
	}
	
	public List<Usuario> getOrderByLogin() {
		return get("login");		
	}
	
	public List<Usuario> getOrderBySexo() {
		return get("sexo");		
	}
	
	// Listagem genérica
	private List<Usuario> get(String orderBy) {	
		List<Usuario> usuarios = new ArrayList<Usuario>();
		try {
			String sql = "SELECT * FROM usuario" + 
			            ((orderBy.trim().length() == 0) ? "" : (" ORDER BY " + orderBy));
			PreparedStatement st = conexao.prepareStatement(sql);
			ResultSet rs = st.executeQuery();	           
	        while(rs.next()) {	            	
	        	Usuario u = new Usuario(
	        		rs.getInt("codigo"), 
	        		rs.getString("login"), 
	        		rs.getString("senha"), 
	        		rs.getString("sexo").charAt(0)
	        	);
	            usuarios.add(u);
	        }
	        st.close();
		} catch (Exception e) {
			System.err.println("Erro ao listar usuários: " + e.getMessage());
		}
		return usuarios;
	}

	// Listar apenas do sexo masculino
	public List<Usuario> getSexoMasculino() {
		List<Usuario> usuarios = new ArrayList<Usuario>();
		try {
			String sql = "SELECT * FROM usuario WHERE sexo = 'M'";
			PreparedStatement st = conexao.prepareStatement(sql);
			ResultSet rs = st.executeQuery();	           
	        while(rs.next()) {	            	
	        	Usuario u = new Usuario(
	        		rs.getInt("codigo"), 
	        		rs.getString("login"), 
	        		rs.getString("senha"), 
	        		rs.getString("sexo").charAt(0)
	        	);
	            usuarios.add(u);
	        }
	        st.close();
		} catch (Exception e) {
			System.err.println("Erro ao listar usuários masculinos: " + e.getMessage());
		}
		return usuarios;
	}
	
	// Atualizar usuário
	public boolean update(Usuario usuario) {
		boolean status = false;
		try {  
			String sql = "UPDATE usuario SET login = ?, senha = ?, sexo = ? WHERE codigo = ?";
			PreparedStatement st = conexao.prepareStatement(sql);
			st.setString(1, usuario.getLogin());
			st.setString(2, usuario.getSenha());
			st.setString(3, String.valueOf(usuario.getSexo()));
			st.setInt(4, usuario.getCodigo());
			st.executeUpdate();
			st.close();
			status = true;
		} catch (SQLException e) {  
			System.err.println("Erro ao atualizar: " + e.getMessage());
		}
		return status;
	}
	
	// Excluir usuário
	public boolean delete(int codigo) {
		boolean status = false;
		try {  
			String sql = "DELETE FROM usuario WHERE codigo = ?";
			PreparedStatement st = conexao.prepareStatement(sql);
			st.setInt(1, codigo);
			st.executeUpdate();
			st.close();
			status = true;
		} catch (SQLException e) {  
			System.err.println("Erro ao excluir: " + e.getMessage());
		}
		return status;
	}
	
	// Autenticação (login/senha)
	public boolean autenticar(String login, String senha) {
		boolean resp = false;
		try {
			String sql = "SELECT * FROM usuario WHERE login = ? AND senha = ?";
			PreparedStatement st = conexao.prepareStatement(sql);
			st.setString(1, login);
			st.setString(2, senha);
			ResultSet rs = st.executeQuery();
			resp = rs.next();
	        st.close();
		} catch (Exception e) {
			System.err.println("Erro na autenticação: " + e.getMessage());
		}
		return resp;
	}	
}
