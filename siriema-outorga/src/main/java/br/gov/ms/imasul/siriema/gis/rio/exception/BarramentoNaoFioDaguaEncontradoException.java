package br.gov.ms.imasul.siriema.gis.rio.exception;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;

public class BarramentoNaoFioDaguaEncontradoException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	private DeclaracaoUso declaracaoUso;
	
	public BarramentoNaoFioDaguaEncontradoException(String mensagem) {
		super(mensagem);
	}
	
	public BarramentoNaoFioDaguaEncontradoException(String mensagem, DeclaracaoUso declaracaoUso) {
		super(mensagem);
		this.declaracaoUso = declaracaoUso;
	}
	
	public BarramentoNaoFioDaguaEncontradoException() {
		
	}

	public DeclaracaoUso getDeclaracaoUso() {
		return declaracaoUso;
	}
	
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}
}
