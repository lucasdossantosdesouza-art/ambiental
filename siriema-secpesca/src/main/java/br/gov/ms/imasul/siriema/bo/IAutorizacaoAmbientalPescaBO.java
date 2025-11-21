
package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.imasul.siriema.entity.MunicipioAutorizacaoPesca;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAutorizacaoAmbientalPescaBO extends IBaseBO<AutorizacaoAmbientalPesca> {
	
	List<MunicipioAutorizacaoPesca> getMunicipioAutorizacaoPescas(AutorizacaoAmbientalPesca model) throws SGIException;
		
	AutorizacaoAmbientalPesca save(AutorizacaoAmbientalPesca model,
		List<MunicipioAutorizacaoPesca> municipioAutorizacaoPescas, Boolean checkCienteNormativo) throws SGIException;
	
	/**
	 * Valida a adição (não adiciona) o mesmo municipio
	 * @param variavel Variável a ser verificada
	 * @param list Lista que receberá a variável
	 * @throws SGIException
	 */
	public void validateAddMunicipioAutorizacaoPesca(MunicipioAutorizacaoPesca municipioAutorizacaoPesca, List<MunicipioAutorizacaoPesca> listaMunicipioAutorizacaoPescas) throws SGIException;
	
	/**
	 * Método para validar não permitir autorização sem municipios associados
	 * @throws SGIException
	 */
	public void validateEmptyListMunicipioAutorizacaoPesca(List<MunicipioAutorizacaoPesca> listaMunicipioAutorizacaoPescas) throws SGIException;
	
	public void setDatasAutorizacaoAmbientalPesca(AutorizacaoAmbientalPesca autorizacaoAmbientalPesca) throws SGIException;
	
	/**
	 * Método para carregar as autorizações ambientais de pesca amadora/desportiva por requerente
	 * @return List<AutorizacaoAmbientalPesca>
	 * @throws SGIException
	 */
	public List<AutorizacaoAmbientalPesca> findAllByRequerente(PessoaFisica requerente) throws SGIException;
	
	/**
	 * Método para calcular o valor da autorização ambiental de pesca amadora/desportiva 
	 * @param modalidadePeriodo
	 * @return valor da Autorização Ambiental
	 * @throws SGIException
	 */
	public Double findValorAutorizacaoByModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) throws SGIException;
	
	/**
	 * Método para a impressão do relatório sintético de autorização ambiental de pesca
	 * @param listAutorizacaoAmbientalPesca
	 * @return JasperPrint
	 * @throws SGIException
	 * @throws JRException
	 */
	public JasperPrint imprimirListaAutorizacaoAmbientalPesca(String caminhoRelatorio, List<AutorizacaoAmbientalPesca> listAutorizacaoAmbientalPesca) throws SGIException, JRException;
	
	/**
	 * Método para a impressão da ("carteira") autorização ambiental de pesca amadora/desportiva
	 * @param listAutorizacaoAmbientalPesca
	 * @return JasperPrint
	 * @throws SGIException
	 * @throws JRException
	 */
	public JasperPrint imprimirAutorizacaoAmbientalPesca(String caminhoRelatorio, AutorizacaoAmbientalPesca autorizacaoAmbientalPesca, Connection conn) throws SGIException, JRException;
	
	/**
	 * Método para recuperar a autorização ambiental de pesca pelo código de segurança e situação ativa da autorização
	 * @param codigoSeguranca
	 * @return AutorizacaoAmbientalPesca
	 * @throws SGIException
	 */
	public AutorizacaoAmbientalPesca findByCodigoSegurancaSituacao(String codigoSeguranca) throws SGIException;

	public JasperPrint imprimirAutorizacaoAmbientalSintetico(String caminhoRelatorio,
			Map<String, Object> filters, Connection conn) throws SGIException,
			JRException;

	public Boolean isIdoso(PessoaFisica pessoaLogada);
	
}