package model;

import model.enums.TipoServico;

public class Servico {
	private TipoServico tipo;
	private String nome;
	private static Double valor;
	
	public Servico(TipoServico tipo, String nome, Double valor) {
		this.tipo = tipo;
		this.nome = nome;
		this.valor = valor;
	}
	
	private void gerenciarServicos(Servico serv) {
		
	}
	
	public void visualizarServicos() {
		
	}
	
	
	//======== getters setters =======================

	public TipoServico getTipo() {
		return tipo;
	}

	public void setTipo(TipoServico tipo) {
		this.tipo = tipo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public static Double getValor(TipoServico tipo) {
		if (tipo.equals(TipoServico.ADAPTACAO))
			return 5000.00;
		else if (tipo.equals(TipoServico.DESENVOLVIMENTO))
			return 7000.00;
		else
			return 4000.00;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}
	
	
	
}
