/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import br.com.nexen.florestal.facade.FacadeImprimirBoleto;
import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 06/12/2010
 */
public class FacadeInsertBoleto extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.
	 * XFacadeContext)
	 */
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Validator.assertRequired( facadeContext.getFields().get( "dataVencimento" ), "Data do vencimento obrigatória!" );
		Validator.assertRequiredAtLeast( "O valor em Uferms ou Real deve ser preenchido!", facadeContext.getFields().get( "valorUferms" ), facadeContext.getFields().get( "valorReal" ) );
		Validator.assertRequired( facadeContext.getFields().get( "tipoArrecadacaoBoleto.pkTipoArrecadacaoBoleto" ), "Tipo de Arrecadação obrigatório!" );
		Validator.assertRequired( facadeContext.getFields().get( "situacaoBoleto" ), "Situação do boleto obrigatória!" );

		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser( facadeContext.getRequest().getLoginUser().getPkUser() );
		if ( tecnico != null ) {
			facadeContext.getFields().put( "tecnico.pkPessoa", tecnico.getPkPessoa() );
			facadeContext.getFields().put( "centroInformacao.pkCentroInformacao", tecnico.getPropriedadesTecnico().getCentroInformacao().getPkCentroInformacao() );
		} else {
			throw new FacadeErrorException( "Não foi possível recuperar o usuário desta operação!" );
		}

		SimpleDateFormat simpleDateFormat = new SimpleDateFormat( "dd/MM/yyyy" );

		try {
			Calendar cal = Calendar.getInstance();
			cal.set( Calendar.HOUR, 0 );
			cal.set( Calendar.MINUTE, 0 );
			cal.set( Calendar.SECOND, 0 );
			cal.set( Calendar.MILLISECOND, 0 );
		    int hoje = cal.get(Calendar.DAY_OF_MONTH);
		    cal.set(Calendar.DAY_OF_MONTH,hoje-1);
			Date now = cal.getTime();
			Date dataVencimento =
					simpleDateFormat.parse( facadeContext.getFields().get( "dataVencimento" ).toString() );
			if ( dataVencimento.before( now ) ) {
				throw new FacadeInfoException( "A data de vencimento deve ser igual ou maior que a data de hoje." );
			}
		} catch ( ParseException e ) {
			throw new FacadeErrorException( "Data de vencimento inválida!" );
		}

		// Recupera a data do sistema para incluir no banco de dados.
		facadeContext.getFields().put( "dataEmissao", new SimpleDateFormat( "dd/MM/yyyy hh:mm:ss" ).format( new Date() ) );

		if ( facadeContext.getFields().get( "valorReal" ) != null
				&& facadeContext.getFields().get( "valorReal" ).equals( "" ) ) {
			facadeContext.getFields().put( "valorReal", NumberUtil.convertToString( this.getValorReal( facadeContext ) ) );
		}

		if ( facadeContext.getFields().get( "valorUferms" ) != null
				&& facadeContext.getFields().get( "valorUferms" ).equals( "" ) ) {
			facadeContext.getFields().put( "valorUferms", NumberUtil.convertToString( this.getValorUferms( facadeContext ) ) );
		}
	}

	@Override
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Boleto boleto = (Boleto) facadeContext.getAttribute( FacadeInsert.PERSISTED_MODEL );
		facadeContext.setAttribute( "boleto", boleto );
		FacadeImprimirBoleto facadeImprimirBoleto = new FacadeImprimirBoleto();
		facadeImprimirBoleto.execute( facadeContext );
	}

	/**
	 * Método para recuperar o valor real do boleto. O técnico vai digitar o valor em
	 * UFERMS e este método irá transformar em real.
	 * 
	 * @param facadeContext
	 * @return
	 */
	private Double getValorReal( XFacadeContext facadeContext ) {
		Double valorUferms =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "valorUferms" ).toString() );
		Boleto boleto = new Boleto();
		return boleto.getValorUfermsAtual() * valorUferms;
	}

	/**
	 * Método para recuperar o valor em uferms do boleto. O técnico vai digitar o valor em
	 * Real e este método irá transformar em uferms.
	 * 
	 * @param facadeContext
	 * @return
	 */
	private Double getValorUferms( XFacadeContext facadeContext ) {
		Double valorReal =
				NumberUtil.convertToDouble( facadeContext.getFields().get( "valorReal" ).toString() );
		Boleto boleto = new Boleto();
		return valorReal / boleto.getValorUfermsAtual();
	}
}
