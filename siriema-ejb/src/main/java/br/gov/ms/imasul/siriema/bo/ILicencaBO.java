package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;
import java.util.EnumSet;
import java.util.List;

/**
 *
 */
@Local
public interface ILicencaBO extends IBaseBO<Licenca> {

	public List<Licenca> findAllByRequerente(Pessoa pessoa);
	
	public List<Licenca> findAllByProcessoESituacao(Processo processo, SituacaoLicenca situacaoLicenca);

	public List<Licenca> findAllByProcessoESituacoes(Processo processo, EnumSet<SituacaoLicenca> situacoesLicenca);
	
	public List<Licenca> findAll();
	
	public List<Licenca> findAllByProcessos(Pessoa pessoa);
	
	public Licenca findLicencaByCodigoSeguranca(String codigoSeguranca);
	
	public Licenca emitir(Licenca model, List<CondicionanteEspecifica> litCondicionante) throws SGIException;
	
	public Licenca cancelar(Licenca model) throws SGIException;
	
	public Licenca save(Licenca model, List<CondicionanteEspecifica> listCondicionante) throws SGIException, ConstraintViolationException;
	
	public Licenca save(Licenca model, PessoaFisica tecnico)	throws SGIException, ConstraintViolationException;
	
	public Licenca atualizaBlocosECondicionantes(Licenca model) throws SGIException, ConstraintViolationException;

	public Licenca imprimirLicencaAutomatica(Processo processo) throws SGIException;

	public Licenca emitirLicencaAutomatica(Licenca model) throws SGIException;
	
	public void validarLicencaParaImpressao(Processo model) throws SGIException;

	public boolean estaLicencaPodeSerImpressa(Licenca model, Processo processo) throws SGIException;

	public void validarSeEstaLicencaPodeSerImpressaEletronicamente(Processo model) throws SGIException;

	public boolean isPessoaNaturezaJuridica(Processo processo) throws SGIException;

	public boolean estaLicencaNaoEstaPaga(Processo processo) throws SGIException;

	public  boolean isento(Processo processo) throws SGIException;

    boolean validaNumeroARTVazioParaAlgunsBlocosDetalhamentos(Integer processoID);

    List<Licenca> findAllByPkProcesso (Integer pkProcesso);

	byte[] getLicencaAssinada(Integer licencaId) throws SGIException;

	byte[] getLicencaAssinadaExterna(Integer licencaId) throws SGIException;

	boolean deveImprimirLicencaAssinadaExterna(Processo processo);

	boolean deveImprimirLicencaAssinadaExterna(Licenca licenca);

	boolean isLicencaAutomatica(Processo processo) throws SGIException;

	boolean isLicencaManual(Processo processo) throws SGIException;

	boolean isLicencaEspecial(Processo processo) throws SGIException;
}