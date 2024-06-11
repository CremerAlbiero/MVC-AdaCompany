package model;

import dao.exceptions.ExceptionDAO;

public interface Administracao {
	
	void cadastraAdmin(Usuario user) throws ExceptionDAO;
	void alterarOrcamento(Orcamento orc);
	void alterarServico(String tipoServ, Double valor) throws ExceptionDAO;
	void editarOrcamento(Orcamento orc, int escolha);
	void alterarStatusOrcamento(Orcamento orc, int escolha);
	void editarOrcamento();
	
	
	//void addMsgChatbot();
	//void removerMsgChatbot();
}
