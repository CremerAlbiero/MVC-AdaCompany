package model;

import java.util.ArrayList;
import java.util.List;

public final class Cliente extends Usuario {
	private Integer CNPJ;
	private List<Orcamento> listaOrcamentos = new ArrayList<>();
	
	public Cliente() {
		//teste em orcamento. remover depois construtor vazio.
	}
	
	public Cliente(Integer CNPJ, String nomeCompleto, Integer ID, String email, String senha, Integer telefone) {
		super(nomeCompleto, ID, email, senha, telefone);
		this.CNPJ = CNPJ;
	}

	@Override
	public void editarPerfil(Usuario usuario) {
		
	}

	public Integer getCNPJ() {
		return CNPJ;
	}

	public void setCNPJ(Integer cNPJ) {
		CNPJ = cNPJ;
	}

}
