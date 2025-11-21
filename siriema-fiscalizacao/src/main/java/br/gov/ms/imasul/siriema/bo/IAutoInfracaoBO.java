package br.gov.ms.imasul.siriema.bo;

import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.UnidadeMonetaria;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.wrapper.CobrancaWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAutoInfracaoBO extends IBaseBO<AutoInfracao> {
	

	List<AutoInfracaoBoleto> getAutoInfracaoBoletos(AutoInfracao model)
			throws SGIException;
	
	Boolean checkBoletosPagos(AutoInfracao model);

	void cancelar(AutoInfracao model) throws SGIException;

	List<AutoInfracao> findFiltered(Map<String, Object> filters);

	List<AutoInfracao> findAll();
	
	public void deleteAutoDigitalizadoArquivo(AutoInfracao model, AutoDigitalizado arquivo) throws SGIException;
	
	public void deleteAutoTecnico(AutoInfracao model, AutoTecnico autoTecnico) throws SGIException;
	
	public List<AutoTecnico> findAutoTecnicosByAutoInfracao(AutoInfracao autoInfracao) throws SGIException;

	public List<AutoInfracao> findAllByPessoa(Pessoa pessoa) throws SGIException;

	public List<ReferenciaLegal> getReferenciaLegais(AutoInfracao model);
	
	public void cancelarBoletosEmitidos(AutoInfracao model); 

	List<AutoInfracaoReferencia> getAutoInfracaoReferencias(AutoInfracao model);


	AutoInfracao save(AutoInfracao model,
			List<AutoInfracaoBoleto> autoInfracaoBoletos, UnidadeMonetaria unidadeMonetaria)
			throws SGIException;

	public Boolean checkBoletosCancelados(AutoInfracao model);

	public AutoInfracao toggleNulo(AutoInfracao model);
	
	public boolean validaEmissaoBoleto(AutoInfracao model) throws SGIException;

	public List<AutoInfracaoBoleto> findAllBySituacaoBoleto(AutoInfracao model,
			EnumSet<SituacaoBoleto> situacoesBoleto, boolean include)
			throws SGIException;

	Boolean checkBoletosEmitidos(AutoInfracao model);

	public double getValorPago(AutoInfracao model);

	public boolean verificaModificacaoMulta(AutoInfracao model);

    List<AutoInfracao> getAutoByLaudoConstatacao(LaudoConstatacao laudoConstatacao);

    public List<Boleto> getBoletos(AutoInfracao model) throws SGIException;

	public List<AutoInfracao> findAllNaoPagoComBoletos() throws SGIException;
	
	public List<ReferenciaLegal> getIdAndName();
	
	public void anyAutoInfracaoReferencia(List<AutoInfracaoReferencia> lista, AutoInfracaoReferencia autoInfracaoReferencia) throws SGIErrorException;

	/**
	 * Retorna todos os números dos termos concatenados com ","
	 * @param autoInfracaoId
	 * @return
	 * @throws SGIException
	 */
	public String getNumerosTermos(Integer autoInfracaoId) throws SGIException;

	public List<AutoInfracaoBoleto> recuperaAutoInfracaoBoletosBySPI(String spi);
	
	List<ReferenciaLegal> autoCompleteReferenciaLegalByNome(String nome) throws SGIException, Exception;

	List<ReferenciaLegal> autoCompleteReferenciaLegalByCodigo(String codigoReferenciaLegal) throws SGIException, Exception;
	
	List<MovimentoBoleto> getMovimentoBoletos(Boleto model) throws SGIException;

	Date getDataPagamentoBoleto(Boleto boleto);

	List<Boleto> autoCompleteBoletoByNumero(Integer numeroBoleto);

	public AutoInfracaoBoleto findByBoleto(Boleto boleto);

	public List<AutoInfracao> findAllDiferentePagoAndNaoSeAplicaComBoletos();

	public List<AutoInfracaoBoleto> findAllAutoInfracaoBoletoDiferenteCancelado(AutoInfracao model);

	public Double converterUFERMStoReais(Double valorUferms);

	public void emitirCobranca(AutoInfracao model, CobrancaWrapper cobranca,Pessoa pessoaLogada);

	public List<AutoInfracao> findAllByNulo(Boolean nuloQuery, QueryPaging paging)
			throws SGIException;

	UnidadeMonetaria getUnidadeMonetariaByAutoInfracao(AutoInfracao ai);

	void validarAcessoACobranca(AutoInfracao model);

	public void atualizaSituacaoPagamentoAutoInfracao(AutoInfracao model);

	void deleteAutoInfracaoReferencias(AutoInfracao model);

	void deleteAutoInfracaoBoletos(AutoInfracaoBoleto autoInfracaoBoleto);

	Boolean checkBoletosPagosSave(AutoInfracao model);

}