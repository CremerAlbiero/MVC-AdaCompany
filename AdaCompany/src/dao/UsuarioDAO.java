package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.exceptions.ExceptionDAO;
import model.Cliente;
import model.Funcionario;
import model.Orcamento;
import model.Usuario;
import model.enums.StatusOrcamento;
import model.enums.TipoServico;

public class UsuarioDAO {

	public void cadastrar(Usuario user) throws ExceptionDAO {
		
		String sqlUsuario = "insert into Usuario(NomeCompleto, Email, Senha, Telefone, TipoUsuario) value (?,?,?,?,?)";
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
			
			//TipoUsuario BIT no BD.
			if (user instanceof Cliente) {
				pStatementUsuario.setBoolean(5, false); //Cliente
			} else {
				pStatementUsuario.setBoolean(5, true); //Admin
			}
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
		
	public ArrayList<Usuario> consultarUsuarios(String nome, int tipoConsulta) throws ExceptionDAO {
        String sqlCliente = "SELECT u.*, c.Telefone AS clienteTelefone, c.Endereco, c.NomeCliente, c.CNPJ " +
                            "FROM Usuario u JOIN Cliente c ON u.ID = c.fk_UsuarioID " +
                            "WHERE ";
        
        String sqlFuncionario = "SELECT u.*, f.NomeFuncionario, f.Cargo " +
                                "FROM Usuario u JOIN Funcionario f ON u.ID = f.fk_UsuarioID " +
                                "WHERE ";
        if (tipoConsulta == 1) {
        	sqlCliente += "u.NomeCompleto LIKE ?";
        	sqlFuncionario += "u.NomeCompleto LIKE ?";
        	
        } else {//consulta no email
        	sqlCliente += "u.Email LIKE ?";
        	sqlFuncionario += "u.Email LIKE ?";
        }

        PreparedStatement pStatementCliente = null;
        PreparedStatement pStatementFuncionario = null;
        Connection connection = null;
        ArrayList<Usuario> usuarios = new ArrayList<>();

        try {
            connection = new ConexaoBD().getConnection();
            
            // cliente
            pStatementCliente = connection.prepareStatement(sqlCliente);
            pStatementCliente.setString(1, "%" + nome + "%");
            ResultSet rsCliente = pStatementCliente.executeQuery();
            while (rsCliente.next()) {
                Cliente cliente = new Cliente();
                cliente.setNomeCompleto(rsCliente.getString("NomeCompleto"));
                cliente.setEmail(rsCliente.getString("Email"));
                cliente.setTelefone(rsCliente.getString("clienteTelefone"));
                cliente.setEndereco(rsCliente.getString("Endereco"));
                cliente.setCNPJ(rsCliente.getString("CNPJ"));
                usuarios.add(cliente);
            }
            
            // funcionario
            pStatementFuncionario = connection.prepareStatement(sqlFuncionario);
            pStatementFuncionario.setString(1, "%" + nome + "%");
            ResultSet rsFuncionario = pStatementFuncionario.executeQuery();
            while (rsFuncionario.next()) {
                Funcionario funcionario = new Funcionario();
                funcionario.setNomeCompleto(rsFuncionario.getString("NomeCompleto"));
                funcionario.setEmail(rsFuncionario.getString("Email"));
                funcionario.setTelefone(rsFuncionario.getString("Telefone"));
                funcionario.setCargo(rsFuncionario.getString("Cargo"));
                usuarios.add(funcionario);
            }
            
        } catch (SQLException e) {
            throw new ExceptionDAO("Erro consultando usuários: " + e);
        } finally {
            try {
                if (pStatementCliente != null) pStatementCliente.close();
                if (pStatementFuncionario != null) pStatementFuncionario.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e);
            }
        }
        return usuarios;
    }
}


