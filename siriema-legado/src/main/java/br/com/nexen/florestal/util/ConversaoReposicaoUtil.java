package br.com.nexen.florestal.util;

import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.FatorConversao;
import br.com.nexen.florestal.model.Produto;
import br.com.nexen.florestal.model.Unidade;
import br.com.nexen.xfweb.util.QueryUtil;

/**
 * Classe utilitária para conversão de base de reposição florestal
 * <p>Title: CFLORESTAL - Sistema de Controle Florestal</p>
 * <p>Description: SEMARH - Sistema de Controle Florestal</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author Tamara Coutinho
 * @version 1.0, 13/05/2005, Tamara Coutinho, Criação da classe
 */

public class ConversaoReposicaoUtil {

  /**
   * Esta metodo faz conversão de um produto em uma unidade para outro produto em outra unidade
   * 
   * @param produtoOrigem Produto
   * @param produtoDestino Produto
   * @param unidadeOrigem Unidade
   * @param unidadeDestino Unidade
   * @param valor Double
   * @return Double
   */
  public static Double converter(Produto produtoOrigem, Unidade unidadeOrigem, Produto produtoDestino, Unidade unidadeDestino,
                                  Double valor) {
	  Map<String, Object> criteria = new HashMap<String, Object>();
	  criteria.put("produtoOrigem.pkProduto", produtoOrigem.getPkProduto());
	  criteria.put("produtoDestino.pkProduto", produtoDestino.getPkProduto());
	  criteria.put("unidadeOrigem.pkUnidade", unidadeOrigem.getPkUnidade());
	  criteria.put("unidadeDestino.pkUnidade", unidadeDestino.getPkUnidade());
	  
	  FatorConversao fatorConversao = QueryUtil.find(FatorConversao.class, criteria);
	  return fatorConversao.getFator()*valor;
  }
}
