
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.EtapaCentroInformacao;
import br.gov.ms.imasul.siriema.entity.EtapaEvento;
import br.gov.ms.imasul.siriema.entity.Evento;
import br.gov.ms.imasul.siriema.entity.Fluxo;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.Transicao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IEtapaBO extends IBaseBO<Etapa> {
	
	List<Transicao> getTransicoes(Etapa model) throws SGIException;

	List<Etapa> getEtapas(Etapa model) throws SGIException;
	
	List<EtapaEvento> getEtapaEventos(Etapa model) throws SGIException;

	List<Evento> getEventos(Etapa model) throws SGIException;
	
	List<EtapaCentroInformacao> getEtapaCentroInformacoes(Etapa model) throws SGIException;

	List<CentroInformacao> getCentroInformacoes(Etapa model) throws SGIException;
	
	Etapa save(Etapa model,
		List<Transicao> transicoes,
		List<EtapaEvento> etapaEventos,
		List<EtapaCentroInformacao> etapaCentroInformacoes) throws SGIException;

	List<Etapa> getEtapasParaEncaminhamento(Etapa etapa,
			Fluxo fluxo) throws SGIException;
	
	List<Etapa> getProximaEtapa(Etapa model) throws SGIException;

	List<Etapa> findEtapasByFluxos(List<Fluxo> fluxos) throws SGIException;

	void deleteEtapa(Etapa etapa) throws SGIException;

	List<Etapa> findAllByTipoProcesso(
			TipoProcessoAdministrativo tipoProcessoAdministrativo)
			throws SGIException;

   Etapa findEtapaAnaliseTecnica() throws SGIException;


	EtapaCentroInformacao findEtapaCentroInformacaoByEtapaValidGerAndFluxoOutorga() throws SGIException;

	List<Etapa> findEtapasByNome(String nome) throws SGIException;

	Etapa findEtapaByNomeAndFluxo(String nome, Integer idFluxo) throws SGIException;

}
			