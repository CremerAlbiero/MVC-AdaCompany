package model;

import model.enums.StatusOrcamento;
import model.enums.TipoServico;

public class Orcamento {
	private Usuario usuario;
	private double valor;
	private TipoServico tipoServico;
	private String descricao;
	private StatusOrcamento status;
	
	
	public Orcamento(Usuario usuario, TipoServico tipo, String descricao) {
		this.usuario = usuario;
		this.valor = Servico.getValor(tipo);
		this.tipoServico = tipo;
		this.descricao = descricao;
		this.status = StatusOrcamento.ANALISE;
	}

	// ==== getters setters ====
	public Usuario getUsuario() {
		return usuario;
	}

	public double getValor() {
		return valor;
	}

	protected void setValor(double valor) {
		this.valor = valor;
	}
	
	protected void setTipoServico(TipoServico tipo) {
		this.tipoServico = tipo;
	}

	private TipoServico getTipoServico() {
		return tipoServico;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public StatusOrcamento getStatus() {
		return status;
	}

	public void setStatus(StatusOrcamento status) {
		this.status = status;
	}
	
	
	public void gerarOrcamento(Orcamento orc) {
		//passar para DAO
	}
        
        

}
