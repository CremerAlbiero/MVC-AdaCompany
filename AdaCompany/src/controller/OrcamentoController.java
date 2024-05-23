package controller;

import dao.exceptions.ExceptionDAO;
import model.Cliente;
import model.Orcamento;
import model.Usuario;
import model.enums.TipoServico;

public class OrcamentoController {
	
	public OrcamentoController() {}
	
	public boolean gerarOrcamento(Usuario user, TipoServico tipoServico, String descricao) throws ExceptionDAO {
		if (user != null && tipoServico != null && !descricao.isEmpty()) {
			Orcamento orc = new Orcamento(user, tipoServico, descricao);
			orc.gerarOrcamento(orc);
			return true;
		}
		
		else
			return false;
	}
	
	public TipoServico getTipoSelecionado(String tipo) {
            TipoServico tipoServico;
            if (tipo.equals("Adaptação de Site")) {
                tipoServico = TipoServico.ADAPTACAO;
            } else if (tipo.equals("Desenvolvimento de Site")) {
                tipoServico = TipoServico.DESENVOLVIMENTO;
            } else {
                tipoServico = TipoServico.CONSULTORIA;
            }
            return tipoServico;
        }

            
}
