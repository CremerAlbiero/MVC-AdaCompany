package model;

import java.io.Serializable;
import java.sql.Date;

import dao.OrcamentoDAO;
import dao.exceptions.ExceptionDAO;
import model.enums.StatusOrcamento;
import model.enums.TipoServico;

public class Orcamento implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Date dataCriacao;
	private Date dataValidade;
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
		this.dataCriacao =  new Date(System.currentTimeMillis());
		
        this.dataValidade = Date.valueOf(dataCriacao.toLocalDate().plusMonths(4));
	}
	
	public void gerarOrcamento(Orcamento orc) throws ExceptionDAO {
		new OrcamentoDAO().cadastrarOrcamento(orc); //salva no BD.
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

	public TipoServico getTipoServico() {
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

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public Date getDataValidade() {
		return dataValidade;
	}

	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}
   

}
