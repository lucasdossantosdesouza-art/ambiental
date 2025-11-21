
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.text.ParseException;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/**
 * Interface para Analise de Processo Outorga
 */
@Local
public interface IAnaliseOutorgaBO extends IBaseBO<Outorga> {

	List<HistoricoBlockchain> recuperaHistoricoBlockchainAnaliseTecnicaOutorga(Integer processoOutorgaId)throws SGIException;

	List<HistoricoBlockchain> recuperaHistoricoBlockchainProcessoOutorga(Integer processoOutorgaId)throws SGIException;

	List<HistoricoBlockchain> recuperaHistoricoBlockchainProcessoOutorgaDocumento(Integer processoOutorgaId)throws SGIException;

	void validaAssumir(Outorga model, PessoaFisica tecnicoLogado) throws SGIException;

	void assumir(Outorga model,
			PessoaFisica tecnico) throws SGIException;

	void reter(Tramitacao tramitacaoNova,
			Outorga model, PessoaFisica tecnicoLogado)
			throws SGIException;

	void validaReter(Outorga model, PessoaFisica tecnicoLogado)
			throws SGIErrorException;

	void validaTramitar(Outorga model, PessoaFisica tecnicoLogado)
			throws SGIErrorException;

	void tramitar(Tramitacao tramitacaoNova, Outorga model) throws SGIException;

	void tramitarSomenteProcessosOutorga(Tramitacao tramitacaoNova, Outorga model) throws SGIException;

	void validaFormar(Outorga model) throws SGIException;

	void recusarFormar(Outorga model, String motivoRecusa, PessoaFisica tecnicoLogado)
			throws SGIException, FalhaEnvioEmailException;

	void formar(
			Outorga model,
			CentroInformacao setor,
			PessoaFisica tecnicoLogado,
			Etapa etapa,
			List<ProcessoAdministrativoDocumento> documentosAnexo,
			Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapDocumentosParticipe)
			throws SGIException;

	OficioPendencia receberAR(OficioPendencia oficio, PessoaFisica tecnico)
			throws SGIException;

	List<Outorga> findMinhaPauta(Pessoa tecnico, boolean permissaoPortaria, QuerySorting sorting,
			QueryPaging paging) throws SGIException;

	Long getRowCountMinhaPauta(Pessoa tecnico, boolean permissaoPortaria)
			throws SGIException;

	List<Outorga> findPautaGeral(Pessoa tecnico, CentroInformacao centroInformacao,
			QuerySorting sorting, QueryPaging paging) throws SGIException;

	Long getRowCountPautaGeral(CentroInformacao centroInformacao)
			throws SGIException;

	List<Outorga> findPreProcesso(QuerySorting sorting, QueryPaging paging)
			throws SGIException;

	Long getRowCountPreProcesso() throws SGIException;

	List<Outorga> findPendenteAR(int startingAt, int maxPerPage)
			throws SGIException;

	List<Fluxo> findFluxos() throws SGIException;

	AnaliseTecnicaOutorga criarAnaliseTecnicaSeNaoExistir(Outorga model,
			EtapaAnaliseTecnicaOutorga etapaAtualAnalise, int indice);

	List<AnaliseTecnicaOutorga> getAnaliseTecnicaOutorgas(Outorga model)
			throws SGIException;

	List<AnaliseTecnicaOutorga> findAnalisesTecnicaByOutorgaAndEtapas(
			Outorga model,
			EnumSet<EtapaAnaliseTecnicaOutorga> etapas) throws SGIException;

	AnaliseTecnicaOutorga findJustificativaDeferimentoByNumero(Outorga model) throws SGIException;

	boolean existePendenciaNaEtapa(AnaliseTecnicaOutorga analiseTecnicaOutorga)
			throws SGIException;

	AnaliseTecnicaOutorga saveAnaliseTecnica(AnaliseTecnicaOutorga analiseTecnica,
			boolean concluirEtapa, Boolean etapaDeferia);

    void enviaEmailParticipesRenovacaoProcessoIndeferido(Outorga outorga) throws FalhaEnvioEmailException;

    List<AnaliseTecnicaOutorga> getListAnaliseTecnicaByOutorga(
			Outorga model);

	List<PendenciaAnaliseTecnicaOutorga> findPendenciasAnaliseTecnica(
			AnaliseTecnicaOutorga analiseTecnicaOutorga);

	ProcessoAdministrativoPendencia registrarPendenciaAnalise(Outorga model,
			ProcessoAdministrativoPendencia pendencia,
			AnaliseTecnicaOutorga analiseTecnica, PessoaFisica responsavelCriacao) throws SGIException;

	void deletePendenciaAnaliseTecnica(
			PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnica);

	PendenciaAnaliseTecnicaOutorga updatePendenciaAnalise(
			PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnicaEdit);

	List<CondicionanteEspecificaAnaliseTecnicaOutorga> getCondicionanteEspecificaAnaliseTecnicaOutorgas(
			AnaliseTecnicaOutorga model) throws SGIException;

	CondicionanteEspecificaAnaliseTecnicaOutorga saveCondicionanteEspecifica(AnaliseTecnicaOutorga analiseTecnica,
			ProcessoAdministrativoCondicionanteEspecifica condicionanteEspecifica)throws SGIException;

	void deletarCondicionante(
			CondicionanteEspecificaAnaliseTecnicaOutorga especificaAnaliseTecnicaOutorga);
	
	List<DeclaracaoUso> findDeclaracaoUsosByProcessoOutorga(Outorga outorga);

	List<PendenciaAnaliseTecnicaOutorga> getListPendenciaByAnaliseTecnica(
			AnaliseTecnicaOutorga analiseTecnicaOutorga);
	
	OficioPendencia saveOficioPendenciaOutorga(Outorga model,
			OficioPendencia oficio,
			List<ProcessoAdministrativoPendencia> listPendencia, PessoaFisica responsavelCriacao)
			throws SGIException;

	OficioPendencia encerrarOficioPendenciaOutorga(Outorga model,
			OficioPendencia oficio) throws SGIException;

	Outorga cancelar(Outorga model) throws SGIException;
	
	boolean validaPendenciasNaConclusao(Outorga model) throws SGIException;

	void concluirAnaliseTecnicaOutorga(Outorga model, Tramitacao tramitacao, PessoaFisica responsavelAprovacao, AnaliseTecnicaOutorga analiseTecnica,
			boolean concluiEtapa, boolean isDeferimento) throws SGIException;
	
	List<MemoriaCalculoEmpreendimento> getMemoriaCalculoEmpreendimentoOutorgas(Outorga model) throws SGIException;

	void notificaCancelamentoOutorga(Outorga model);
	
	List<ProcessoOutorgaDeclaracaoUso> findDURHsByAquifero(DeclaracaoUso durh,CorpoDagua aquifero);

	MemoriaCalculoDisponibilidadeHidrica saveMemoriaCalculoDisponibilidadeHidrica(Outorga model, DeclaracaoUso declaracaoUso, MemoriaCalculoCaptacaoSubterranea mcdh) throws Exception;

	boolean validaVolumeAtualMunicipiosAquifero(MemoriaCalculoCaptacaoSubterranea mcdh);

	Map<String, String> geraGraficoHistoricoAquiferoPortaria(CorpoDagua aquifero)	throws ParseException;
	
	String buscaTiposPontoInterferenciaFormatados(Outorga o);
	
	String buscaTiposFinalidadeUsoFormatados(Outorga o);
	
	void calculaVariacaoReservaExplotavel(DeclaracaoUso DURH, Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoDisponibilidadeHidricaMap) throws Exception;

	List<ProcessoOutorgaDeclaracaoUso> findProcessoOutorgaDeclaracaoUsosByProcessoOutorga(Outorga outorga);

	void atualizaDebitoAquifero(Outorga model,Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaMap) throws Exception;

	void validarSaldoAquifero(Outorga model,Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaMap) throws Exception;

	Outorga insertDocumentosComplementares(Outorga model,List<ProcessoAdministrativoDocumento> listDocumentosComplementares, List<ProcessoAdministrativoDocumento> listDocumentos);
	
	List<ProcessoAdministrativoDocumento> getProcessoOutorgaDocumentosComplementares (Outorga model) throws SGIException;

	void saveDocumentosComplementares(
			Outorga model,
			List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos,
			List<ProcessoAdministrativoDocumento> listDocumentosComplementares,
			PessoaFisica tecnico) throws SGIException;

	void removeDocumentoComplementar(ProcessoAdministrativoDocumento pad,
			List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos)
			throws SGIException;

	void processarDisponibilidadeHidricaBarramento(
			MemoriaCalculoBarramento mcb, DeclaracaoUso declaracaoAnalisada, String urlMapQ95,
			String urlMapQmlp, Double percentualQ95,
			Double percentualTrechoReduzido, Outorga model, Pessoa tecnico, List<DeclaracaoUso> declaracoesDoProcesso)
			throws Exception;

	MemoriaCalculoBarramento saveMemoriaCalculoBarramento(
			MemoriaCalculoBarramento mcb, Outorga model, Pessoa tecnico,
			DeclaracaoUso durh, Boolean fila) throws Exception;

	MemoriaCalculoCaptacaoSuperficial saveMemoriaCalculoCaptacaoSuperficial(
			MemoriaCalculoCaptacaoSuperficial mccs, Outorga model,
			Pessoa tecnico, DeclaracaoUso durh, Boolean fila) throws Exception;

	void processarDisponibilidadeHidricaCaptacaoSuperficial(
			MemoriaCalculoCaptacaoSuperficial mccs, DeclaracaoUso durh,
			String urlMap, Double percentualQ95, Outorga model, Pessoa tecnico, List<DeclaracaoUso> declaracoesDoProcesso)
			throws Exception;

	void processarDisponibilidadeHidricaLancamento(Outorga model,
			MemoriaCalculoLancamento memoriaCalculoLancamento,
			DeclaracaoUso durh, String urlMap, PessoaFisica tecnicoLogado, List<DeclaracaoUso> declaracoesDoProcesso) throws Exception;

	void refreshProcessoOutorgaDeclaracaoUso(ProcessoOutorgaDeclaracaoUso podu);

	List<DeclaracaoUsoImpeditivaCalculoAjusante> getDeclaracaoUsoImpeditivaAjusante(
			MemoriaCalculoSuperficial mcs);

	boolean validaVolumeAtualSistemaAquiferoMunicipio(
			MemoriaCalculoCaptacaoSubterranea calculoCaptacaoSubterranea, Municipio municipio);

	boolean validaVolumeAtualSistemaAquifero(
			MemoriaCalculoCaptacaoSubterranea calculoCaptacaoSubterranea);

	boolean memoriaCalculoColetivoQuantitativoIsSuficiente(MemoriaCalculoSuperficial memoriaCalculo);
 
	boolean memoriaCalculoColetivoQualitativoIsSuficiente(MemoriaCalculoSuperficial memoriaCalculo);

	List<Outorga> findPendenteRelatorio(int startingAt,int maxPerPage) throws SGIException;

	MemoriaCalculoLancamento saveMemoriaCalculoLancamento(
			MemoriaCalculoLancamento mcl, Outorga model, Pessoa tecnico,
			DeclaracaoUso durh, Boolean fila) throws Exception;

	FormularioOutorgaCNAR40 inicializaFormularioCNAR40(Outorga model,
			DeclaracaoUso declaracaoUso,
			MemoriaCalculoCaptacaoSubterranea memoriaCalculo);

	void saveFormularioOutorgaCNAR40(FormularioOutorgaCNAR40 formularioOutorgaCNAR40);

	void alterarSituacaoDURHsParaOutorgado(Outorga model) throws SGIException;

	boolean possuiProcessoOutorgaPreRequisito(Outorga model);

	boolean possuiProcessoOutorgaTransferido(Outorga model);

	void alterarSituacaoProcessoPreRequisitoParaVencida(Outorga model);

	void alterarSituacaoPortariaOutorgaParaRevogada(Outorga model);

	void alterarSituacaoDURHsDeProcessoDeOutorgaComPreRequisito(Outorga model);

	void validarSePortariaFoiEmitida(Tramitacao tramitacaoNova, Outorga model) throws SGIErrorException;

	void validarSePortariaAssinadaEDigitalizadaFoiAnexada(Tramitacao tramitacaoNova, Outorga model) throws SGIErrorException;

	Outorga findProcessoTransferenciaDeferidoByNumeroProcessoTransferido(Outorga outorga) throws SGIErrorException;

	List<Outorga> findProcessosTransferenciaDeferidoByNumeroProcessoTransferido(Outorga outorga) throws SGIErrorException;

	Outorga findProcessoOutorgaDeferidoParaAnexarPortariaByNumero(String numeroProcessoOutorga) throws SGIErrorException;

	DeclaracaoUso getDeclaracaoUsoByProcessoVinculado(String numeroDURH, Outorga outorga );

	MemoriaCalculoSuperficial processarArquivoAreaDrenagem(MemoriaCalculoSuperficial mccs) throws Exception ;

	Outorga evictOutorgaCacheById(Integer idoutorga);

    void concluirAnaliseProcessoTransferido(Outorga model, Pessoa tecnicoLogado);
    void concluirAnaliseProcessoRenovado(Outorga model, Pessoa tecnicoLogado);

    void enviaEmailParticipesRenovacaoProcessoDeferido(Outorga processoOutorgaRenovacao) throws FalhaEnvioEmailException;
}
			