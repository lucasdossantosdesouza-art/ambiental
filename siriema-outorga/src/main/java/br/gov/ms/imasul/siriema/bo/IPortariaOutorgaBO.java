
package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.servlet.http.HttpServletRequest;

import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.entity.AnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PortariaOutorga;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPortariaOutorgaBO extends IBaseBO<PortariaOutorga> {

	PortariaOutorga insertOrUpdatePortariaOutorga(Outorga outorga, Pessoa tecnico,
			Integer prazoVigencia,
			List<AnaliseTecnicaOutorga> etapasProcessoOutorga) throws SGIException;

	PortariaOutorga findBySituacaoAndProcessoOutorga(Outorga outorga,
			SituacaoPortariaOutorga situacao) throws SGIException;

	PortariaOutorga updateEmissaoPortariaOutorga(
			PortariaOutorga portariaOutorga, Pessoa tecnico)
			throws SGIException;

	List<PortariaOutorga> findAllByProcessoOutorga(Outorga outorga)
			throws SGIException;

	List<PortariaOutorga> findAllByProcessoOutorgaAndEmitida(Outorga outorga)
			throws SGIException;
	
	void cancelarPortariaOutorga(PortariaOutorga portariaOutorga);

	boolean isRelatorioPortaria(Outorga outorga);

	String geraTextoCondicionantes(Outorga outorga,PortariaOutorga portaria);

	Map<String, Object> geraParametrosPortaria(PortariaOutorga portariaOutorga,
			HttpServletRequest request, boolean portariaIndeferida);

    Map<String, Object> geraParametrosPortaria(String pessoaLogada, PortariaOutorga portariaOutorga, HttpServletRequest request, boolean portariaIndeferida, Outorga outorga);

	PortariaOutorga snapshotPortariaOutorga(PortariaOutorga portariaOutorga, Pessoa tecnico) throws SGIException;

	PortariaOutorga findLastPortariaByOutorgaAndSituacao(Outorga outorga,SituacaoPortariaOutorga situacaoPortaria) throws SGIException;

	String geraCodigoSeguranca(PortariaOutorga model);

	byte[] getPortariaOutorgaAssinada(Integer portariaOutorgaId) throws SGIException;

	boolean deveImprimirPortariaAssinadaExterna(PortariaOutorga portariaOutorga);

	boolean temPortariaAssinadaEmitidaPorOutorga(Outorga outorga);

    PortariaOutorga snapshotPortariaOutorgaComPrazoVigencia(Outorga outorga, Integer prazoVigencia, PortariaOutorga portariaOutorga, Pessoa loggedIn);
}