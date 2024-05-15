package model;

public interface Administracao {
	
	void cadastraAdmin();
	void alterarOrcamento(Orcamento orc);
	void alterarServico(Servico serv);
	void editarOrcamento(Orcamento orc, int escolha);
	void alterarStatusOrcamento(Orcamento orc, int escolha);
	void editarOrcamento();
	
	//void addMsgChatbot();
	//void removerMsgChatbot();
}
