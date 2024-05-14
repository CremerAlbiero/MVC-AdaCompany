package model;

import model.enums.TipoServico;

public class Servico {
	private TipoServico tipo;
	private String nome;
	private Double valor;
	
	public Servico(TipoServico tipo, String nome, Double valor) {
		super();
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

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}
	
	
	
	
	

}
