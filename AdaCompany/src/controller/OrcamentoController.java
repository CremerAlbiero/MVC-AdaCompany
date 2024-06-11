package controller;

import java.util.ArrayList;

import dao.exceptions.ExceptionDAO;
import model.Orcamento;
import model.Usuario;
import model.enums.TipoServico;

public class OrcamentoController {
	
	public OrcamentoController() {}
	
	public boolean gerarOrcamento(Usuario user, String tipo, String descricao) throws ExceptionDAO {
		if (user != null && tipo != null && !descricao.isEmpty()) {
			TipoServico tipoServ = ServicoController.getTipoSelecionado(tipo);
			Orcamento orc = new Orcamento(user, tipoServ, descricao);
			orc.gerarOrcamento(orc);
            return true;
		}
		else
                    return false;
	}
	
	public static ArrayList<Orcamento>listarOrcamentos() throws ExceptionDAO {
		return Orcamento.listarOrcamentos();
	}
            
}
