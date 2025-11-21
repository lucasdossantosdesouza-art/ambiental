package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IOficioPendenciaBO extends IBaseBO<OficioPendencia> {

	public List<OficioPendencia> findAllByProcessoAdministrativo(
			ProcessoAdministrativo processo) throws SGIException;

	public List<OficioPendencia> findAllByProcessoAdministrativoAndSituacao(
			ProcessoAdministrativo processoAdministrativo,
			SituacaoOficioPendencia situacaoOficioPendencia)
			throws SGIErrorException;

	public void enviaEmailParticipes(
			List<ProcessoAdministrativoParticipe> participes,
			Map<String, Object> campos, String subject, String path)throws FalhaEnvioEmailException;

	public List<OficioPendencia> findAllByProcessoAdministrativoDiferenteSituacao(
			ProcessoAdministrativo processo, EnumSet<SituacaoOficioPendencia> situacao)
			throws SGIException;

	public OficioPendencia findOneByProcessoAdministrativoAndSituacao(
			ProcessoAdministrativo processoAdministrativo,
			SituacaoOficioPendencia situacaoOficioPendencia)
			throws SGIErrorException;

	public List<ProcessoAdministrativoPendencia> getListProcessoAdministrativoPendencia(
			OficioPendencia model) throws SGIException;

	public OficioPendencia save(OficioPendencia model,
			List<ProcessoAdministrativoPendencia> listPendencia)
			throws SGIException;
	
	public OficioPendencia save(OficioPendencia model, PessoaFisica responsavelCriacao)
			throws SGIException;

	public OficioPendencia newInstance(ProcessoAdministrativo processo, PessoaFisica responsavelCriacao)
			throws SGIException;

	public OficioPendencia setupOficioPendencia(OficioPendencia model,
			ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao) throws SGIException;

	public OficioPendencia enviaOficio(OficioPendencia model,
									   ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao, CAR car)throws SGIException;

	void geraDataVencimento(OficioPendencia model, Integer prazoOficio);

	void atualizaDataVencimento(OficioPendencia model, Integer prazoOficio);

	public Integer getOrdem(OficioPendencia model);

	public int setaERetornaOrdemMaxima(
			List<ProcessoAdministrativoPendencia> listPendencia);

	public OficioPendencia novoOficioPendenciaAnaliseSegundoLimiteOficio(
			ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao);

	public OficioPendencia findLastByProcessoAdministrativo(
			ProcessoAdministrativo processo) throws SGIException;
	
	public OficioPendencia findLastByProcessoAdministrativoSituacao(
			ProcessoAdministrativo processo,	SituacaoOficioPendencia situacao) throws SGIException;

	public Boolean possuiuOficiosEnviados(ProcessoAdministrativo model);

	List<OficioPendencia> findOficioPendenciaEnviadoByProcesso(Integer processo);
}