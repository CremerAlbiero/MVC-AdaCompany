package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.exceptions.ExceptionDAO;
import model.Cliente;
import model.Funcionario;
import model.Usuario;

public class UsuarioDAO {

	public void cadastrarUsuario(Usuario user) throws ExceptionDAO {
		
		String sqlUsuario = "insert into Usuario(NomeCompleto, Email, Senha, Telefone) value (?,?,?,?)";
		String sqlCliente = "insert into Cliente(NomeCliente, Telefone, Endereco, CNPJ, fk_UsuarioID) value (?,?,?,?,?)";
		String sqlFuncionario = "insert into Funcionario(NomeFuncionario, Cargo, fk_UsuarioID) VALUES (?, ?, ?)";
		
		Connection connection = null;
		PreparedStatement pStatementUsuario = null;
		PreparedStatement pStatementCliente = null;
		PreparedStatement pStatementFuncionario = null;
		ResultSet generatedKeys = null;
		
		try {
			connection = new ConexaoBD().getConnection();
			pStatementUsuario = connection.prepareStatement(sqlUsuario,  PreparedStatement.RETURN_GENERATED_KEYS);
			pStatementUsuario.setString(1, user.getNomeCompleto());
			pStatementUsuario.setString(2, user.getEmail());
			pStatementUsuario.setString(3, user.getSenha());
			pStatementUsuario.setString(4, user.getTelefone());
			pStatementUsuario.executeUpdate();
			
			//O ID do user deve ser referenciado na tabela Cliente/Funcionario como chave estrangeira.
			generatedKeys = pStatementUsuario.getGeneratedKeys();
            if (generatedKeys.next()) {
                int userID = generatedKeys.getInt(1);
			
				if (user instanceof Cliente) {
		            Cliente cliente = (Cliente) user;
		            pStatementCliente = connection.prepareStatement(sqlCliente);
	                pStatementCliente.setString(1, cliente.getNomeCompleto());
	                pStatementCliente.setString(2, cliente.getTelefone());
	                pStatementCliente.setString(3, cliente.getEndereco());
	                pStatementCliente.setString(4, cliente.getCNPJ());
	                pStatementCliente.setInt(5, userID);
	                pStatementCliente.executeUpdate();
					
				}
				
				else if (user instanceof Funcionario) {
					Funcionario funcionario = (Funcionario) user;
					pStatementFuncionario = connection.prepareStatement(sqlFuncionario);
	                pStatementFuncionario.setString(1, funcionario.getNomeCompleto());
	                pStatementFuncionario.setString(2, funcionario.getCargo());
	                pStatementFuncionario.setInt(3, userID);
	                pStatementFuncionario.executeUpdate();
				}
            }
		} catch (SQLException e) {
			throw new ExceptionDAO("Erro ao cadastrar o novo usuário: " + e);
			
		} finally {
			try {
				
				if (pStatementUsuario != null) {pStatementUsuario.close();}
				else if (pStatementCliente != null) {pStatementCliente.close();}
				else if (pStatementFuncionario != null) {pStatementFuncionario.close();}
				
			} catch (SQLException e) {
				throw new ExceptionDAO("Erro ao fechar o statement: " + e);
				
			} try {
				if (connection != null) {connection.close();} 
			} catch (SQLException e) {
				throw new ExceptionDAO("Erro ao fechar a conexao do BD:" + e);
			}
		}
		
	}
}
