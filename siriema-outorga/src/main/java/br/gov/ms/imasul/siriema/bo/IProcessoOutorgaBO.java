package br.gov.ms.imasul.siriema.bo;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.MotivoCancelamentoDeclaracaoUso;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.ProcessosDePreRequisitosException;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IProcessoOutorgaBO extends IBaseBO<Outorga> {

	Outorga saveEtapaDeclaracaoUso(Outorga model,
			List<ProcessoOutorgaDeclaracaoUso> declaracoesUsoProcessoOutorga,
			List<ProcessoAdministrativoParticipe> participesProcessoOutorga) throws SGIException;

	Outorga saveEtapaProcessoTransferencia(Outorga model, List<ProcessoAdministrativoParticipe> participesProcessoOutorga) throws SGIException;

	Outorga saveEtapaParticipes(Outorga model,List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipes) throws SGIException;

	Outorga saveEtapaDocumentos(Outorga model, List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos,List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentosComplementares,
			Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento) throws SGIException;

	Outorga concluirProcessoOutorga(Outorga model, Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento)
			throws SGIException;

	List<ProcessoOutorgaDeclaracaoUso> getProcessoOutorgaDeclaracaoUso(
			Outorga model) throws SGIException;

	List<ProcessoAdministrativoDocumento> getProcessoOutorgaDocumentos(
			Outorga model) throws SGIException;

	List<ProcessoAdministrativoDocumento> getProcessoOutorgaDocumentosComplementares (
			Outorga model) throws SGIException;
	
	ConfiguracaoUsoOutorga getConfiguracaoUsoOutorgaByAtributos(
			ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso, TipoProcessoOutorga tipoProcessoOutorga)
			throws SGIException;

	ConfiguracaoOutorgaPonto getConfiguracaoOutorgaPontoByAtributos(
			ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso);

	ConfiguracaoPontoFinalidade getConfiguracaoPontoFinalidadeByAtributos(
			ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso);

	List<GrupoPontoOutorga> getGruposPontoOutorgaByTipoProcesso(
			TipoProcessoOutorga tipoProcessoOutorga) throws SGIException;

	List<Outorga> findByPessoa(Pessoa pessoa, QueryPaging paging)
			throws SGIException;

	Long countByPessoa(Pessoa pessoa) throws SGIException;

	Pessoa getRequerente(Outorga model) throws SGIException;

	Boleto getBoleto(Outorga model) throws SGIException;

	Outorga findByNumero(String numero) throws SGIException;

	Outorga findProcessoOutorgaDeferidoByNumero(String numero) throws SGIException;

	List<DeclaracaoUso> getDeclaracoesUsoByProcessoOutorga(Outorga model);

	List<DeclaracaoUso> findAllDeclaracaoUsoBySituacaoAprovado() throws SGIException;

	List<Outorga> findAllBySituacao(SituacaoOutorga situacao)
			throws SGIException;

	List<Outorga> findByPessoa(Pessoa loggedIn,	QueryPaging defaultPaging, String sortField,String sortOrder) throws SGIException;

	ProcessoOutorgaDeclaracaoUso findProcessoOutorgaDeclaracaoUsoByProcessoAndDeclaracao(
			Outorga outorga, DeclaracaoUso declaracaoUso) throws SGIException;

	Outorga findByNumeroAndNotCanceladoOrRetificadoOrVencida(String numero) throws SGIException;

	ProcessoOutorgaDeclaracaoUso findProcessoOutorgaDeclaracaoUsoByDeclaracaoAndSituacaoProcesso(
			SituacaoOutorga situacao, DeclaracaoUso declaracaoUso)
			throws SGIException;

	void validaPrerequisitosProcesso(Outorga model, DeclaracaoUso declaracaoUso) throws SGIException;

	Boleto emitirBoleto(Outorga model) throws SGIException;

	void saveRelatorioFotografico(Outorga model,	ProcessoAdministrativoDocumento relatorioFotografico, Pessoa pessoa);

    boolean contemProcessoOutorgaPreRequisito(Outorga model);

    boolean contemProcessoOutorgaTransferido(Outorga model);

    boolean possuiProcessoOutorgaVinculadoAEstaDurhQuePermiteEdicaoDestaDeclaracaoUso(DeclaracaoUso declaracaoUso);

	void alterarSituacaoDURHsParaOutorgado(Outorga model);

	List<Outorga> findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida(TipoProcessoAdministrativo tipoProcessoOutorga, Pessoa pessoa, CentroInformacao centroInformacao, boolean requerente);

	List<Outorga> findProcessosPreRequisitosByTipoProcessoAndUsuarioLogado(TipoProcessoAdministrativo tipoProcesso, Pessoa pessoa, boolean requerente)
			throws ProcessosDePreRequisitosException;

    boolean hasCopyDocumentsRequired(Outorga model);

	Outorga addParticipe(Outorga model, Pessoa pessoa, Papel papel);

	ProcessoAdministrativoDocumento checkClonedFile(ProcessoAdministrativoDocumento processoDocumento, Outorga model);

	List<ProcessoAdministrativoDocumento> filterDocumentsCloned(List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos, boolean ordered, List<Documento> typeDocumentsOutorgaRequired);

    List<ProcessoAdministrativoDocumento> filterDocuments(List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos, boolean ordered, List<Documento> typeDocumentsOutorgaRequired);

	boolean todosOsProcessosOutorgaVinculadosAEssaDurhEstaoComSituacaoDeferida(DeclaracaoUso declaracaoUso);

	boolean durhEmSolicitacaoEstaVinculadoAUmProcessoIncompletoEmRetificacaoOuPendente(DeclaracaoUso declaracaoUso);

	List<Outorga> findAllProcessosOutorgasByPreRequisito (Outorga preRequisito);

	List<Outorga> findAllProcessosOutorgasByProcessoTransferido(Outorga processoTransferido);

	List<Outorga> findAllProcessosOutorgaComDurhsAnexadas(Outorga model, List<DeclaracaoUso> declaracaoUsos);

	List<DeclaracaoUso> findAllDURHsASeremAdicionadasAUmProcessoOutorga(Pessoa requerente, SituacaoDeclaracaoUso situacao) throws SGIException;

	boolean existeProcessoVinculadoPermiteCancelarEstaDeclaracaoUso(DeclaracaoUso declaracaoUso);

	boolean isProcessoTransferenciaOutorga(Outorga model);

	Outorga findLastOutorgaTransferidaByReferencia(Outorga model) throws SGIException;

	void verificarAlterarDURHsParaCancelada(Outorga outorga, MotivoCancelamentoDeclaracaoUso motivo);

	List<Outorga> findAllProcessosOutorgasComPortariaVencida(Date dataAtual, SituacaoPortariaOutorga situacaoPortaria, SituacaoOutorga situacaoOutorga);

	List<Outorga> findAllProcessoOutorgaDeferidoByTipoProcesso();

	Long calculaDiferencaEntreDatas(Date dataFinalizacao) throws ParseException;

	Outorga findProcessoPreRequisitoRenovacao(Outorga outorga);

	List<Outorga> findAllProcessoRenovacao(Outorga outorgaPreRequisito);

	Long calculaDiferencaEntreDataInicioAteDataAtual(Date dataCriacao) throws ParseException;
}
			