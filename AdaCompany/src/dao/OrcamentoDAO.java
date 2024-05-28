package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.exceptions.ExceptionDAO;
import model.Orcamento;

public class OrcamentoDAO {
	//CRUD Orcamentos.
	
	public void cadastrarOrcamento(Orcamento orc) throws ExceptionDAO {
	
		String sql = "insert into orcamento(ValidadeOrcamento, DataCriacao, ValorTotal, TipoServico, StatusOrc, Descricao, fk_IDCliente) value (?,?,?,?,?,?,?)";
		PreparedStatement pStatement = null;
		Connection connection = null;
		try {
			connection = new ConexaoBD().getConnection();
			pStatement = connection.prepareStatement(sql);
			pStatement.setDate(1, orc.getDataValidade());
			pStatement.setDate(2, orc.getDataCriacao());
			pStatement.setDouble(3, orc.getValor());
			pStatement.setString(4, orc.getTipoServico().toString());
			pStatement.setString(5, orc.getStatus().toString());
			pStatement.setString(6, orc.getDescricao());
			pStatement.setInt(7, 1); //alterar valor teste "1" para getID() do user logado. 
			
			pStatement.execute();
			
		} catch (SQLException e) {
			throw new ExceptionDAO("Erro ao cadastrar orcamento: " + e);
			
		} finally {
			try {
				if (pStatement != null) {pStatement.close();}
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
