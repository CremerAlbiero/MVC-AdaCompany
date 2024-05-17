package model;

import java.util.Scanner;

import model.enums.StatusOrcamento;
import model.enums.TipoServico;

public class Funcionario extends Usuario implements Administracao {
	String cargo;
	
	public Funcionario(String nomeCompleto, Integer ID, String email, String senha, Integer telefone, String cargo) {
		super(nomeCompleto, ID, email, senha, telefone);
		this.cargo = cargo;
	}
	
    public void tornarFuncionario(Cliente cliente, String cargo, String senhaGenerica) {//novo metodo
        Funcionario novoFuncionario = new Funcionario(
            cliente.getNomeCompleto(),
            cliente.getID(),
            cliente.getEmail(),
            senhaGenerica,
            cliente.getTelefone(),
            cargo
        );
    }
	
    @Override
	public void cadastraAdmin() {
		
	}
	
	public void editarPerfil(Usuario user, int escolha) {
	
	}

	@Override
	public void alterarOrcamento(Orcamento orc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void alterarServico(Servico serv) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void editarOrcamento(Orcamento orc, int escolha) {	
		if (escolha == 1) {
			double novoValor = 50.00;
			orc.setValor(novoValor);
		}
		
		else if (escolha == 2) {
			Scanner sc = new Scanner(System.in);
			int escolhaT = sc.nextInt();
			if (escolhaT == 1)
				orc.setTipoServico(TipoServico.ADAPTACAO);
			else if (escolhaT == 2)
				orc.setTipoServico(TipoServico.CONSULTORIA);
			else if (escolhaT == 3)
				orc.setTipoServico(TipoServico.DESENVOLVIMENTO);
		}
			
		else if (escolha == 3)
			alterarStatusOrcamento(orc, escolha);//escolha precisa de outro input getEscolha();
	}

	@Override
	public void alterarStatusOrcamento(Orcamento orc, int escolha) {
		if (escolha == 1)
			orc.setStatus(StatusOrcamento.ANALISE);
		else if (escolha == 2) 
			orc.setStatus(StatusOrcamento.CANCELADO);
		else if (escolha == 3)
			orc.setStatus(StatusOrcamento.CONCLUIDO);
		else
			orc.setStatus(StatusOrcamento.DESENVOLVIMENTO);
		
	}

	@Override
	public void editarOrcamento() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void editarPerfil(Usuario user) {
		// TODO Auto-generated method stub
		
	}


}
