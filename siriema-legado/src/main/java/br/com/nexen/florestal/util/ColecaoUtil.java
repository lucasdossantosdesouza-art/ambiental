package br.com.nexen.florestal.util;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/**
 * Classe utilitária para tratar coleções
 * @author jkuhnen
 *
 */
public class ColecaoUtil {
	
	/**
	 * Recebe uma coleção como parâmetro e devolve um Iterator dessa coleção,
	 * caso não existir nada na coleção devolve iterator vazio
	 * @param colecao
	 * @return iterator
	 * 
	 * @author jkuhnen
	 */
	public static Iterator<?> getIterator(Collection<?> colecao){
		Iterator<?> it = null;
		if(colecao != null && colecao.size() > 0){
			it = colecao.iterator();
		}else{
			it = Collections.EMPTY_LIST.iterator();
		}
		return it;
	}

}
