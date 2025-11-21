package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import net.sf.jasperreports.engine.JRException;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.imasul.siriema.domain.TipoEtapa;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUsoEmpreendimento;
import br.gov.ms.imasul.siriema.entity.DocumentoDeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author lcmaia
 *
 */
@Local
public interface IDeclaracaoUsoBO extends IBaseBO<DeclaracaoUso> {

	<E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException;

	public BlockchainMiltecResponseDTO registraBlockchain(DeclaracaoUso model, boolean desconectar);

	List<DeclaracaoUso> findAllInterno() throws SGIException;

	List<DeclaracaoUso> findAllExterno(Pessoa pessoa) throws SGIException;

	void enviarDeclaracaoUso(DeclaracaoUso model) throws SGIException, FalhaEnvioEmailException;

	void validarDeclaracaoUso(DeclaracaoUso model, PessoaFisica sessionTecnico) throws SGIException;

	void recusarDeclaracaoUso(DeclaracaoUso model, PessoaFisica sessionTecnico) throws SGIException;

	void cancelarDeclaracaoUso(DeclaracaoUso model) throws SGIException;

	void vencerDeclaracaoUso(DeclaracaoUso model) throws SGIException;
	
	List<DeclaracaoUso> findByRequerente(Integer[] pontos, Pessoa requerente) throws SGIException;
	
	/**
	 * Método para duplicar um declaração de uso envida como parametro
	 * @param declaracaoUso
	 * @return DeclaracaoUso
	 * @throws SGIException
	 */
	DeclaracaoUso duplicateDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException;

	/**
	 * Método para retificar uma declaração de uso (este método duplica e altera a situacao da nova declaracao para INCOMPLETA)
	 * @param declaracaoUso
	 * @return DeclaracaoUso
	 * @throws SGIException
	 */
	DeclaracaoUso retificarDeclaracaoUso(Integer idDeclaracaoUsoAntecessora, DeclaracaoUso declaracaoUso) throws SGIException;
	
	/**
	 * Método para criar o JasperPrint do relatório, feito desta maneira porque preciso terminar esse ticket
	 * na sprint #6.
	 * @param model
	 * @throws JRException 
	 */
	Map<String,Object> imprimeCertificadoDeclaracaoUso(String caminhoRelatorio, DeclaracaoUso model) throws JRException;

	/**
	 * Método para duplicar a Declaração de Uso pelo Requerente
	 * @param declaracaoUso
	 * @return
	 * @throws SGIException
	 */
	DeclaracaoUso duplicarDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException;

	DeclaracaoUso findAllDeclaracoesGeradas(DeclaracaoUso model) throws SGIException;

	List<DeclaracaoUso> findByPontosInterferencia(List<Integer> pontos) throws SGIException;
	
	List<DeclaracaoUso> findByPontosInterferencia(DeclaracaoUso model, Integer[] pontos) throws SGIException;
	
	List<DeclaracaoUsoEmpreendimento> getDeclaracaoUsoEmpreendimentos(DeclaracaoUso model) throws SGIException;

	List<Empreendimento> getEmpreendimentos(DeclaracaoUso model) throws SGIException;
	
	DeclaracaoUso save(DeclaracaoUso model, List<DeclaracaoUsoEmpreendimento> listDeclaracaoUsoEmpreendimentos) throws SGIException;
	
	void outorgarDeclaracaoUso(DeclaracaoUso model) throws SGIException;

	Integer[] getPontosPorWKT(DeclaracaoUso model);

	List<DeclaracaoUso> findAllByRequerente(Pessoa requerente) throws SGIException;

	List<DeclaracaoUso> findDeclaracaoUsoByNumero(String numero) throws SGIException;

	List<DeclaracaoUso> findDeclaracaoUsoByNumeroAndRequerente(
			Pessoa requerente, String numero) throws SGIException;

	List<DeclaracaoUso> findAllByRequerenteAndSituacao(Pessoa requerente,
			SituacaoDeclaracaoUso situacao, EnumSet<TipoEtapa> tipoEtapa) throws SGIException;

	List<DeclaracaoUso> findAllByRequerenteAndTipoPontoInterferencia(
			Pessoa requerente, TipoPontoInterferencia tipoPonto) throws SGIException;

	List<DeclaracaoUso> findDeclaracaoUsoByNumeroAndTipoPontoInterferencia(
			String numero, TipoPontoInterferencia tipoPonto) throws SGIException;

	List<DeclaracaoUso> findDeclaracaoUsoByNumeroRequerenteAndTipoPontoInterferencia(
			Pessoa requerente, String numero, TipoPontoInterferencia tipoPonto) throws SGIException;

	List<DeclaracaoUso> findAllInterno(Integer startingAt, Integer maxPerPage) throws SGIException;

	List<DeclaracaoUso> findAllExterno(Pessoa requerente, Integer startingAt, Integer maxPerPage) throws SGIException;

	Long countAllInterno() throws SGIException;

	Long countAllExterno(Pessoa requerente) throws SGIException;

	void deleteConfiguracaoVazaoCaptacoes(DeclaracaoUso model) throws SGIException;

	DeclaracaoUso saveDeclaracaoVazaoCaptacao(DeclaracaoUso model, List<ConfiguracaoVazaoCaptacao> configuracaoVazaoCaptacao) throws SGIException;

	List<ConfiguracaoVazaoCaptacao> getConfiguracaoVazaoCaptacoes(DeclaracaoUso model) throws SGIException;

	List<DeclaracaoUso> findAllByRequerenteAndTipoFinalidadeAndNotTipoPonto(
			Pessoa requerente, DeclaracaoUso model) throws SGIException;

	ConfiguracaoVazaoCaptacao getMaxConfiguracaoVazaoCaptacaoByDeclaracaoUso(DeclaracaoUso model) throws SGIException;

	DeclaracaoUso findByFinalidadeUso(FinalidadeUso finalidade) throws SGIException;

	boolean hasPendencia(DeclaracaoUso model);

	List<DeclaracaoUso> findAllDURHsInsignificantes(Set<SituacaoDeclaracaoUso> situacoes, List<TipoPontoInterferencia> tipos, List<CorpoDagua> subBacias)
			throws SGIException;

	List<DeclaracaoUso> findAllSujeitaAOutorgaAndUsaAgua(List<TipoPontoInterferencia> tipos, List<CorpoDagua> subBacias) throws SGIException;

	boolean isValid(FinalidadeUso finalidadeUso, boolean realizadoEmBarramento);

	List<DeclaracaoUso> recuperaRefereciaDeclaracaoUso(DeclaracaoUso model)throws SGIException;

	List<HistoricoBlockchain> recuperaHistoricoBlockchainDeclaracaoUso(Integer declaracaoUsoId)throws SGIException;

	List<HistoricoBlockchain> recuperaHistoricoBlockchainPendencia(Integer declaracaoUsoId)throws SGIException;

	void validaSeEstaComProcessoOutorgaCancelado(DeclaracaoUso model);

	boolean possuiProcessoVinculado(DeclaracaoUso model);
	
	List<DocumentoDeclaracaoUso> findAllDocumentosByDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException;

	void adicionarDocumentoDeclaracaoUso(DocumentoDeclaracaoUso documento,
			List<DocumentoDeclaracaoUso> documentos, DeclaracaoUso declaracao, Pessoa pessoa)
            throws SGIException, FalhaEnvioEmailException;

	void removerDocumentoDeclaracaoUso(DocumentoDeclaracaoUso documento,
			List<DocumentoDeclaracaoUso> documentos);

	void deferirDeclaracaoUsoOutorgada(DeclaracaoUso model) throws SGIException;

	DeclaracaoUso findLastDURHTransferidaByReferencia(DeclaracaoUso model) throws SGIException;
}
