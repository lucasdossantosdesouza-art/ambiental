package br.gov.ms.imasul.siriema.webservice;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.webservice.sisla.Bacia;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IClienteSISLA{

	public Integer inserirImovel(Integer pkImovel, Integer tipoShapeImovel,
			Boolean ativo, Integer codigoProjecao, String shapeWKT)
			throws SGIException;

	public Integer removerImovel(Integer pkImovel, String tipoShapeImovel)
			throws SGIException;

	public Integer inserirEmpreendimento(Integer pkEmpreendimento, String tipo,
			boolean ativo, Integer projecao, String shpeWKT)
			throws SGIErrorException;

	public Integer ativarDesativarEmpreendimento(Integer pkEmpreendimento,
			Integer gid, String tipoEmpreendimento, boolean ativo)
			throws SGIErrorException;

	public Integer recuperarEmpreendimento(Integer pkEmpreendimento,
			Integer gid, String tipoEmpreendimento) throws SGIErrorException;

	public Integer removerEmpreendimento(Integer pkEmpreendimento, Integer gid,
			String tipoEmpreendimento) throws SGIErrorException;

	public String validarShapeFile(Integer projecao, String shapeWKT)
			throws SGIErrorException;

	public Integer inserirCorpoDagua(Integer pkBacia, Integer projecao,
			boolean ativo, String shapeWKT) throws SGIErrorException;

	public Integer ativarDesativarCorpoDagua(Integer pkBacia, Integer gid,
			boolean ativo) throws SGIErrorException;

	public Bacia recuperarCorpoDagua(Integer pkCorpoDagua, Integer gid)
			throws SGIErrorException;

	public Integer removerCorpoDagua(Integer pkCorpoDagua, Integer gid)
			throws SGIErrorException;

	public Integer inserirPontoInterferencia(boolean ativo, Integer projecao,
			String shapeWKT, String numero) throws SGIErrorException;

	public Integer ativarDesativarPontoInterferencia(Integer gid, boolean ativo)
			throws SGIErrorException;

	public Integer removerPontoInterferencia(Integer gid)
			throws SGIErrorException;

	public List<Integer> recuperarCorpoDaguaWkt(String wkt, Integer codigoProjecao)
			throws SGIErrorException;

	public String recuperarMunicipioWkt(String wkt, Integer codigoProjecao)
			throws SGIErrorException;

	public Integer[] pesquisaPorWKT(String shapeWKT, Integer codigoProjecao,
			Integer margemErro) throws SGIErrorException;

	public List<Integer> pesquisaPontosPorCorposDagua(Integer[] corposDagua,
			Integer margemErro) throws SGIErrorException;

	public Integer inserirPontoMonitoramento(boolean ativo, String shapeWKT, Integer projecao, String numero, String codigoImasul, Integer tipoSistemaId, String latitude, String longitude)  throws SGIErrorException;

	public Integer removerPontoMonitoramento(Integer gid) throws SGIErrorException;

	public Integer ativarDesativarPontoMonitoramento(Integer gid, boolean ativo)  throws SGIErrorException;

	public List<Integer> pesquisaPontoMonitoramentoPorWKT(String wkt, Integer codigoProjecao, Integer margemErro) throws SGIErrorException;

	public List<Integer> pesquisaPontoMonitoramentoPorCorposDagua(List<Integer> corposDagua, Integer margemErro) throws SGIErrorException;

	public Integer ativarDesativarImovel(Integer gid, boolean ativo);

	public Integer removerImovel(Integer id) throws SGIException;

	public Integer removerEmpreendimento(Integer id);
	
	public Integer inserirAproximacao(Integer id, Integer numero) throws SGIErrorException;
	
	public Integer removerAproximacao(Integer id) throws SGIErrorException;

	Integer removerZonaEcologicaEconomica(Integer id) throws SGIErrorException;

	Integer inserirZonaEcologicaEconomica(Integer projecao, String shapeWKT,
			Integer id, String sigla, String nome, Double areaTotal,
			Integer aproximacaoId, String municipios) throws SGIErrorException;

	public Integer inserirPotencialCorredorBiodiversidade(Integer projecao,
			String shapeWKT, Integer id, String nome, Integer aproximacaoId,
			String municipios);

	public Integer removerPotencialCorredorBiodiversidade(Integer id);

	public Integer inserirArcoExpansao(Integer projecao, String shapeWKT,
			Integer id, String sigla, String nome, Integer aproximacaoId,
			String municipios);

	public Integer removerArcoExpansao(Integer id);

	Integer inserirEixoDesenvolvimento(Integer projecao, String shapeWKT,
			Integer id, String sigla, String nome, Integer aproximacaoId,
			String municipios) throws SGIErrorException;

	public Integer removerEixoDesenvolvimento(Integer id);

}