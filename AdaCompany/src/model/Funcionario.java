package model;

import dao.ServicoDAO;
import java.util.ArrayList;

import controller.ServicoController;
import dao.UsuarioDAO;
import dao.exceptions.ExceptionDAO;
import model.enums.StatusOrcamento;

public class Funcionario extends Usuario implements Administracao {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String cargo;
	
	
	public Funcionario() {
		//TESTE BD
	}

	public Funcionario(String nomeCompleto, String email, Integer ID, String senha, String telefone, String cargo) {
		super(nomeCompleto, ID, email, senha, telefone);
		this.cargo = cargo;
	}

	public void editarPerfil(Usuario user, int escolha) {
	
	}
	
	public ArrayList<Usuario> consultarUsuarios(String nome, int tipoConsulta) throws ExceptionDAO {
		return new UsuarioDAO().consultarUsuarios(nome, tipoConsulta);
	}

	@Override
	public void alterarOrcamento(Orcamento orc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void alterarServico(String tipoServ, Double valor) throws ExceptionDAO {
		//UPDATE TABLE SERVICO
		
		new ServicoDAO().alterarServico(ServicoController.getTipoSelecionado(tipoServ).toString(), valor);
		
	}

	@Override
	public void editarOrcamento(Orcamento orc, int escolha) {
		//alterar no BD
	}

	@Override
	public void alterarStatusOrcamento(Orcamento orc, int escolha) {
		if (escolha == 1)
			orc.setStatus(StatusOrcamento.ANALISE);
		else if (escolha == 2) 
			orc.setStatus(StatusOrcamento.CANCELADO);
		else if (escolha == 3)
			orc.setStatus(StatusOrcamento.CONCLUIDO);
		else
			orc.setStatus(StatusOrcamento.DESENVOLVIMENTO);
	}

	@Override
	public void editarOrcamento() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void editarPerfil(Usuario user) {
		// TODO Auto-generated method stub
		
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	@Override
	public void cadastraAdmin(Usuario user) throws ExceptionDAO {
		new UsuarioDAO().cadastrar(user);
		
	}
	

	


}
