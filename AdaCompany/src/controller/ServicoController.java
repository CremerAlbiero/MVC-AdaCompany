/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.enums.TipoServico;

public class ServicoController {
    
    	public static TipoServico getTipoSelecionado(String tipo) {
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
