/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import br.com.nexen.florestal.model.detalhe.Reflorestamento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para inclusão do reflorestamento
 * 
 * @author Daniel Pires Martins
 * @since 26/05/2011
 */
public class FacadePersistReflorestamento extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings( "unchecked" )
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat( "dd/MM/yyyy" );

		Map<String, Object> blocosDetalhamento =
				(Map<String, Object>) facadeContext.getRequest().getSession().getAttribute( "blocosDetalhamento" );

		if ( blocosDetalhamento == null ) {
			blocosDetalhamento = facadeContext.getFields();
		}

		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_especieFlorestal.pkEssencia" ), "Espécie Florestal (Essência) obrigatória." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_sistemaSilvicultural" ), "Sistema Silvicultural obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_tipoExploracao" ), "Tipo de exploração obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_dataInicioCorte" ), "Data de início do corte obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_dataFimCorte" ), "Data de término do corte obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_areaProjetoReflorestamento" ), "Área do projeto de Reflorestamento(ha) obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_areaCorte" ), "Área de Corte(ha) obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_numeroArvoreHectare" ), "Numero de Arvore (ha) obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_numeroArvoreAreaCorte" ), "Número de árvores por área de corte obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_volumeMensurado" ), "Volume Mensurado(m3) obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_dapMedio" ), "DAP Médio(m) obrigatório." );
		Validator.assertRequired( blocosDetalhamento.get( "Reflorestamento_alturaMedia" ), "Altura Média(m) obrigatório." );

		// Validação da data de início e término. A data final não pode ser
		// menor que a data de início.
		try {
			Date dataInicioCorte =
					simpleDateFormat.parse( blocosDetalhamento.get( "Reflorestamento_dataInicioCorte" ).toString() );
			Date dataFimCorte =
					simpleDateFormat.parse( blocosDetalhamento.get( "Reflorestamento_dataFimCorte" ).toString() );
			Integer tipoExploracao =
					new Integer( blocosDetalhamento.get( "Reflorestamento_tipoExploracao" ).toString() );
			if ( Reflorestamento.TipoExploracao.CORTE_RASO.ordinal() != tipoExploracao
					& ( blocosDetalhamento.get( "Reflorestamento_porcentagemCorte" ).toString().equals( "" ) || NumberUtil.convertToDouble( blocosDetalhamento.get( "Reflorestamento_porcentagemCorte" ).toString() ).equals( 0d ) ) ) {
				throw new FacadeInfoException( "A Porcentagem de Corte deve ser informada para o Tipo de Exploração que foi selecionado." );
			}
			if ( dataFimCorte.before( dataInicioCorte ) ) {
				throw new FacadeInfoException( "A data de início do corte deve ser maior que a data do término." );
			}
		} catch ( ParseException e ) {
			throw new FacadeErrorException( "Data de início/término inválida!" );
		}

	}
}
