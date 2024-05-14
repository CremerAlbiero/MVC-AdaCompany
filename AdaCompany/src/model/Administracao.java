package model;

public interface Administracao {
	
	void alterarOrcamento(Orcamento orc);
	void alterarServico(Servico serv);
	void addMsgChatbot();
	void removerMsgChatbot();
	void editarOrcamento(Orcamento orc);
	void alterarStatusOrcamento(Orcamento orc);
	void editarOrcamento();
}
