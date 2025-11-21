package br.com.nexen.florestal.util.agendamento;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.StringTokenizer;

import javax.enterprise.inject.Default;
import javax.persistence.EntityManager;
import javax.persistence.Persistence;

import br.com.nexen.florestal.model.CoeficienteTMF;
import br.com.nexen.florestal.model.ConfiguracaoTMF;
import br.com.nexen.xfweb.util.XContext;

/**
 * Classe de recuperação do valor da TMF
 * 
 * @author Daniel Pires Martins
 * @since 13/10/2010
 * 
 */
@Default
public class JobCoeficienteTMF extends Job {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public void execute() {
		List<ConfiguracaoTMF> listaConfiguracaoTMF = null;
		Scanner input;
		DecimalFormat valorEn = new DecimalFormat("#######,##");
		String caminho = getRootPath() + File.separator + "daems" + File.separator + "carvao";
		EntityManager em = Persistence.createEntityManagerFactory("xfweb").createEntityManager();
		try {
			Set<Integer> listaProduto = this.getCodigos(XContext.VariableModule
					.getVariableByName("CODIGO.PRODUTO.TMF"));

			Set<Integer> listaUnidade = this.getCodigos(XContext.VariableModule
					.getVariableByName("CODIGO.UNIDADE.TMF"));

			Set<Integer> listaTipoOrigem = this.getCodigos(XContext.VariableModule
					.getVariableByName("CODIGO.TIPOORIGEM.TMF"));

			input = new Scanner(new File(caminho));

			if (input.hasNext()) {
				String line = input.next();
				String strValor = line.substring(8, 16) + "," + line.substring(17);
				Double valor = valorEn.parse(strValor).doubleValue();

				// Se o valor recuperado não for vazio
				if (!valor.toString().equals("")) {
					CoeficienteTMF coeficienteTMF = CoeficienteTMF.findByPrecoPautaTMF(valor);
					if (coeficienteTMF != null) {
						listaConfiguracaoTMF = ConfiguracaoTMF.findByListaProdutoUnidadeTipoOrigem(
								listaProduto, listaUnidade, listaTipoOrigem);
						if (listaConfiguracaoTMF != null) {
							Iterator<ConfiguracaoTMF> iterator = listaConfiguracaoTMF.iterator();
							while (iterator.hasNext()) {
								em.getTransaction().begin();
								ConfiguracaoTMF configuracaoTMF = iterator.next();

								// O valor do coeficiente da TMF atual deve ser
								// informado pelo administrador
								if (configuracaoTMF.getCoeficienteTMFAtual() == null) {
									configuracaoTMF.setCoeficienteTMFAtual(0.0);
								}

								// ATENÇÃO: O cálculo eh feito aqui!
								configuracaoTMF.setValor(coeficienteTMF.getPercentualTMF()
										* configuracaoTMF.getCoeficienteTMFAtual());

								em.merge(configuracaoTMF);
								em.getTransaction().commit();
							}
						} else {
							log.error("ATENÇÃO: A configuração da TMF não foi encontrada!");
						}
					} else {
						log.error("ATENÇÃO: O percentual da TMF não foi encontrado!");
					}
				} else {
					log.error("ATENÇÃO: O valor da pauta do carvão não foi recuperado!");
				}
			}
		} catch (NumberFormatException e) {
			log.error("Ocorreu um erro ao recuperar os valores das variáveis de sistema", e);
		} catch (FileNotFoundException e) {
			log.error("Arquivo [" + caminho + "] não encontrado.", e);
			em.getTransaction().rollback();
		} catch (Exception e) {
			log.error("Percentual da TMF não encontrada.", e);
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}

	/**
	 * Método para recuperar os códigos digitados nas variáveis, separados por
	 * vírgula
	 * 
	 * @param entrada
	 * @return Uma lista com códigos únicos
	 */
	private Set<Integer> getCodigos(String entrada) {
		if (entrada != null) {
			StringTokenizer stringTokenizer = new StringTokenizer(entrada, ",");
			// A lista terá códigos únicos
			Set<Integer> codigos = new HashSet<Integer>();
			if (stringTokenizer.countTokens() > 0) {
				while (stringTokenizer.hasMoreElements()) {
					// Retira os possíveis espaços em branco entre os códigos
					codigos.add(Integer.valueOf(stringTokenizer.nextElement().toString().trim()));
				}
			} else {
				codigos.add(Integer.valueOf(entrada));
			}
			return codigos;
		} else {
			return null;
		}
	}
}
