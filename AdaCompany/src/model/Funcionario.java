package model;

public class Funcionario extends Usuario implements Administracao {
	String cargo;
	
	public Funcionario(String nomeCompleto, Integer ID, String email, String senha, Integer telefone) {
		super(nomeCompleto, ID, email, senha, telefone);
		// TODO Auto-generated constructor stub
	}

	private void cadastraAdmin(Usuario user) {
		
	}

	@Override
	public void editarPerfil(Usuario user) {
		// TODO Auto-generated method stub
	}

	@Override
	public void alterarOrcamento(Orcamento orc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void alterarServico(Servico serv) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void addMsgChatbot() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removerMsgChatbot() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void editarOrcamento(Orcamento orc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void alterarStatusOrcamento(Orcamento orc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void editarOrcamento() {
		// TODO Auto-generated method stub
		
	}


}
