package model;

import java.util.ArrayList;
import java.util.List;

public final class Cliente extends Usuario {
	private String CNPJ;
	private List<Orcamento> listaOrcamentos = new ArrayList<>();
	
	public Cliente() {
		//teste em orcamento. remover depois construtor vazio.
	}
	
	public Cliente(String CNPJ, String nomeCompleto, Integer ID, String email, String senha, String telefone) {
		super(nomeCompleto, ID, email, senha, telefone);
		this.CNPJ = CNPJ;
	}

	@Override
	public void editarPerfil(Usuario usuario) {
		
	}

	public String getCNPJ() {
		return CNPJ;
	}

	public void setCNPJ(String CNPJ) {
		this.CNPJ = CNPJ;
	}

}
