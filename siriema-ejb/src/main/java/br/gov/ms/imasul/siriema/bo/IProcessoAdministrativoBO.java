
package br.gov.ms.imasul.siriema.bo;

import java.lang.reflect.InvocationTargetException;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 *
 */
@Local
public interface IProcessoAdministrativoBO extends IBaseBO<ProcessoAdministrativo> {
	
	public List<ProcessoAdministrativoParticipe> getProcessoAdministrativoParticipes(ProcessoAdministrativo model) throws SGIException;
	
	public void insertProcessoAdministrativoParticipes(ProcessoAdministrativo model,
			List<ProcessoAdministrativoParticipe> list) throws SGIException, IllegalAccessException, InvocationTargetException, NoSuchMethodException;

	public List<Pessoa> getPessoas(ProcessoAdministrativo model) throws SGIException;
	
	public List<ProcessoAdministrativoDocumento> getProcessoAdministrativoDocumentos(ProcessoAdministrativo model) throws SGIException;

	public List<Documento> getDocumentos(ProcessoAdministrativo model) throws SGIException;
	
	public ProcessoAdministrativo save(ProcessoAdministrativo model,
		List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes,
		List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) throws SGIException;
	
	public ProcessoAdministrativo save(ProcessoAdministrativo model,
			List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes) throws SGIException;

	public List<Papel> getPapelByPessoa(ProcessoAdministrativo model, Pessoa pessoa) throws SGIException;

	public List<ProcessoAdministrativoParticipe> getProcessoAdministrativoParticipesByPapel(
			ProcessoAdministrativo model, Papel papel) throws SGIException;

	public Pessoa getRequerente(ProcessoAdministrativo model) throws SGIException;

	public List<Pessoa> getRequerentes(ProcessoAdministrativo model)
			throws SGIException;

    Pessoa getRequerenteTransferencia(ProcessoAdministrativo model) throws SGIException;

    public List<Pessoa> getProcuradores(ProcessoAdministrativo model)
			throws SGIException;

	public List<ProcessoAdministrativo> getProcessoAdministrativoByReferencia(
			ProcessoAdministrativo model) throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosNaoAceite(PessoaFisica tecnico, int startingAt, int maxPerPage) throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosEncaminhados(
			PessoaFisica tecnico, int startingAt, int maxPerPage) throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosPendentesCI(
			CentroInformacao centroInformacao, int startingAt, int maxPerPage) throws SGIException;

	public List<ProcessoAdministrativo> findProcessosByPessoaAndPapel(Pessoa pessoa,
			Papel papel);
	
	public List<ProcessoAdministrativo> findAllByFilters(
			Map<String, Object> filters)  throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosAceite(
			PessoaFisica tecnico, int startingAt, int maxPerPage)  throws SGIException;

	public ProcessoAdministrativoParticipe getProcessoByPapelRequerente(ProcessoAdministrativo model) throws SGIException;

	public List<Tramitacao> findAllTramitacoesByProcessoAdministrativo(
			ProcessoAdministrativo model) throws SGIException;
	
	public List<Tramitacao> getTramitacoes(ProcessoAdministrativo model) throws SGIException;
	
	public ProcessoAdministrativo save(ProcessoAdministrativo model,
			List<Tramitacao> tramitacoes,
			List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes,
			List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) throws SGIException;

	public List<Tramitacao> findAllProcessosAceitoNaTramitacao(
			ProcessoAdministrativo model) throws SGIException;;

	public List<Tramitacao> findAllProcessosPendenteNaTramitacao(
			ProcessoAdministrativo model) throws SGIException;;

	public List<Tramitacao> findAllProcessosRecusadoNaTramitacao(
			ProcessoAdministrativo model) throws SGIException;
	
	public List<Tramitacao> findAllProcessosRetidoNaTramitacao(
			ProcessoAdministrativo model) throws SGIException;
	
	public void enviarEmailPendencia(ProcessoAdministrativo model) throws SGIWarnException;
	
	public List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletos(ProcessoAdministrativo model) throws SGIException;

	public List<Boleto> getBoletos(ProcessoAdministrativo model) throws SGIException;

	public ProcessoAdministrativoBoleto getUltimoProcessoAdministrativoBoleto(
			ProcessoAdministrativo model) throws SGIException;

	public ProcessoAdministrativoBoleto getProcessoAdministrativoBoletoAtivacao(
			ProcessoAdministrativo model) throws SGIException;

	public Tramitacao getTramitacaoByParecerRecusaNotNull(ProcessoAdministrativo model)
			throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosAceite(PessoaFisica tecnico)
			throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosNaoAceite(PessoaFisica tecnico)
			throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosEncaminhados(PessoaFisica tecnico)
			throws SGIException;

	public List<ProcessoAdministrativo> findAllProcessosPendentesCI(
			CentroInformacao centroInformacao) throws SGIException;

	public ProcessoAdministrativo getProcessoAdministrativoByNumero(
			String numero) throws SGIErrorException;

	public List<ProcessoAdministrativo> findAllByFilters(
			Map<String, Object> filters, int startingAt, int maxPerPage) throws SGIErrorException;

	public List<ParecerProcessoAdministrativo> getParecerProcessoAdministrativos(
			ProcessoAdministrativo model) throws SGIException;

	public void deleteParecer(
			List<ParecerProcessoAdministrativo> listPareceres,
			ParecerProcessoAdministrativo parecerSelected) throws SGIErrorException;
	
	public OficioPendencia findOficioPendenciaAberto(ProcessoAdministrativo model)
			throws SGIErrorException;

	public TipoProcessoAdministrativo getTipoProcessoAdministrativoByCategoria(
			Map<String, Object> filters) throws SGIException;

	public Etapa getEtapaByFluxoAndTipo(Map<String, Object> filters)
			throws SGIException;

	public	List<OficioPendencia> findOficioPendenciaByProcessoAdministrativoAndManySituacao(
			ProcessoAdministrativo model,
			EnumSet<SituacaoOficioPendencia> enumSituacao) throws SGIException;
	
	public List<ProcessoAdministrativoPendencia> getPendenciasByProcesso(ProcessoAdministrativo model) throws SGIException;

	public List<ProcessoAdministrativoPendencia> getPendenciasByProcessos(ProcessoAdministrativo model) throws SGIException;

	public List<ProcessoAdministrativoPendencia> getPendenciasByProcessoResolvidas(ProcessoAdministrativo model) throws SGIException;

	public List<OficioPendencia> findOficioPendenciaBySituacao(ProcessoAdministrativo model, EnumSet<SituacaoOficioPendencia> situacoes)
			throws SGIErrorException;

	public List<ProcessoAdministrativoPendencia> getPendenciasAbertasByTipo(ProcessoAdministrativo model, EnumSet<TipoPendenciaProcessoAdministrativo> tipos)
			throws SGIException;
	
	public void validaAssumir(ProcessoAdministrativo model, PessoaFisica tecnicoLogado) throws Exception;

	public void assumir(ProcessoAdministrativo model, PessoaFisica tecnico) throws Exception;

	public void reter(Tramitacao tramitacaoNova, ProcessoAdministrativo model, PessoaFisica tecnicoLogado) throws Exception;

	public void validaReter(ProcessoAdministrativo model, PessoaFisica tecnicoLogado) throws Exception;

	public void validaTramitar(ProcessoAdministrativo model, PessoaFisica tecnicoLogado) throws Exception;

	public void tramitar(Tramitacao tramitacaoNova, ProcessoAdministrativo model) throws Exception;
	
	public void validaFormar(ProcessoAdministrativo model) throws Exception;

	public void recusarFormar(ProcessoAdministrativo model, String motivoRecusa, PessoaFisica tecnicoLogado) throws Exception;

	public void formar(ProcessoAdministrativo model, CentroInformacao setor, PessoaFisica tecnicoLogado, Etapa etapa) throws Exception;

	public OficioPendencia receberAR(OficioPendencia oficio, PessoaFisica tecnico) throws Exception;

	public Boleto getUltimoBoleto(ProcessoAdministrativo model) throws SGIException;

	public Boleto getBoletoAtivacao(ProcessoAdministrativo model) throws SGIException;

	public List<ProcessoAdministrativoPendencia> getPendenciasAbertas(ProcessoAdministrativo model) throws SGIException;

	public List<ProcessoAdministrativoDocumento> findAllDocumentosAnaliseTecnicaByProcesso(ProcessoAdministrativo processoAdministrativo) throws SGIException;

	public List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletoBySituacaoBoleto(
			ProcessoAdministrativo model, SituacaoBoleto situacao) throws SGIException;

	public ProcessoAdministrativo cancelar(ProcessoAdministrativo model)
			throws SGIException;

	public void verificaSePodeCriarPendenciasSegundoLimiteDeOficio(
			ProcessoAdministrativo model) throws SGIException;

	public List<ProcessoAdministrativoCondicionanteEspecifica> getCondicionanteEspecificasByProcessoAdministrativo(
			ProcessoAdministrativo model) throws SGIException;

	public ProcessoAdministrativoCondicionanteEspecifica saveCondicionanteEspecifica(
			ProcessoAdministrativo model,
			ProcessoAdministrativoCondicionanteEspecifica condicionanteEspecifica);

	public int getNumeroCondicionanteEspecifica(ProcessoAdministrativo model);

	public ProcessoAdministrativoBoleto getUltimoProcessoAdministrativoBoletoEmitido(
			ProcessoAdministrativo model) throws SGIException;

	ProcessoAdministrativoBoleto getUltimoProcessoAdministrativoBoletoEmitidoByTcraeCar(
			TcraeCar model) throws SGIException;

    void deleteProcessoAdministrativoParticipe(ProcessoAdministrativo model);

	List<ProcessoAdministrativoDocumento> getDocumentosCancelamentoCAR(ProcessoAdministrativo model) throws SGIException;

	void tramitarSomenteProcessosOutorga(Tramitacao tramitacaoNova, ProcessoAdministrativo model) throws Exception;
}
			