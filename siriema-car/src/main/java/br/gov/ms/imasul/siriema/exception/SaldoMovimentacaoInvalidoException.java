package br.gov.ms.imasul.siriema.exception;

import br.gov.ms.imasul.siriema.entity.ContaCorrenteCompensacao;
import br.gov.ms.sgi.crud.exception.SGIException;

public class SaldoMovimentacaoInvalidoException extends SGIException{
	
	private ContaCorrenteCompensacao contaCorrente;
	
	private boolean possuiTransacaoAguardandoAprovacaoOuAprovado = false;
	
	public SaldoMovimentacaoInvalidoException(String message, Level level) {
		super(message, level);
		
	}
	
	public SaldoMovimentacaoInvalidoException(String message, ContaCorrenteCompensacao contaCorrente, Level level){
		super(message, level);
		this.contaCorrente = contaCorrente;
	}
	
	public SaldoMovimentacaoInvalidoException(String message, boolean possuiTransacaoAguardandoAprovacaoOuAprovado, Level level){
		super(message, level);
		this.possuiTransacaoAguardandoAprovacaoOuAprovado = possuiTransacaoAguardandoAprovacaoOuAprovado;
	}
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

    public SaldoMovimentacaoInvalidoException(String message) {
        super(message, Level.ERROR);
    }

    public ContaCorrenteCompensacao getContaCorrente() {
		return contaCorrente;
	}

	public boolean isPossuiTransacaoAguardandoAprovacaoOuAprovado() {
		return possuiTransacaoAguardandoAprovacaoOuAprovado;
	}
}
