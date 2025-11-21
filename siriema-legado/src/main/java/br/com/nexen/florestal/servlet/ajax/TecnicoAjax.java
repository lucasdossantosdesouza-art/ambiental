package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import net.sourceforge.ajaxtags.xml.AjaxXmlBuilder;

import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.PessoaFisica;

/**
 * Classe para pesquisar o técnico pelo centro de informação.
 * A regra para exbibição do dropdown de seleção do técnico depende do tipo definido na etapa.
 * O encaminhamento pode ser obrigatório para o centro de informação, obrigatório para o técnico ou opcional.
 * 
 * Parâmetro: etapa, centroInformacao, montarSelect, idCampo, textoSelect
 * 
 * @author Daniel Pires Martins
 * @since 12/08/2011
 */
public class TecnicoAjax extends BaseAjaxServlet {

	private static final long serialVersionUID = 361739001765527690L;
	

	/**
	 * Método para montar um select com os técnicos
	 * 
	 * @param idCampo
	 *            Nome/Id do campo
	 * @param textoSelect
	 *            Mensagem que aparecerá no select quando não selecionado
	 * @param lista
	 *            Lista de técnicos
	 * @param pkEtapa
	 *            Chave primária da etapa
	 * @return
	 */
	private String montarDropDown( String idCampo, String textoSelect, List<PessoaFisica> lista, Integer pkEtapa ) {
		StringBuffer select = new StringBuffer();

		Etapa etapa = Etapa.findByPrimaryKey( pkEtapa );
		if ( etapa != null ) {
			select.append( "<input type='hidden' name='etapa.pessoal' id='etapa.pessoal' value='"
					+ etapa.getPessoal() + "'>" );

			// Obrigatório para o centro de informação. Isto quer dizer que o técnico não poderá ser
			// selecionado no formulário.
			if ( etapa.getPessoal() == Etapa.ENCAMINHAMENTO_CENTROINFORMACAO ) {
				select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value=''>" );
				select.append( "Encaminhamento obrigatório para o centro de informação." );

				// Obgridatório ou opcional, a rotina exibe o dropdown no formulário e passa o campo hidden
				// etapa.pessoal para a que a rotina possa validar a obrigatoriedade do preenchimento.
				// Mesmo assim o combo sempre eh exibido.
			} else if ( etapa.getPessoal() == Etapa.ENCAMINHAMENTO_OBRIGATORIO
					|| etapa.getPessoal() == Etapa.ENCAMINHAMENTO_OPCIONAL ) {
				if ( lista != null && lista.size() > 0 ) {
					if ( lista.size() == 1 & etapa.getPessoal() == Etapa.ENCAMINHAMENTO_OBRIGATORIO ) {
						PessoaFisica tecnico = lista.get( 0 );
						select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo
								+ "' value='" + tecnico.getPkPessoa() + "'>" );
						select.append( tecnico.getNome() );
					} else {
						select.append( "<select name='" + idCampo + "' id='" + idCampo + "'>" );
						select.append( "<option value='' checked='checked'>" + textoSelect + "</option>" );
						for ( PessoaFisica tecnico : lista ) {
							select.append( "<option value='" + tecnico.getPkPessoa() + "'>"
									+ tecnico.getNome() + "</option>" );
						}
						select.append( "</select>" );
					}
				} else {
					select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo
							+ "' value=''>" );
					select.append( "Nenhum registro encontrado." );
				}
			}
		} else {
			select.append( "<input type='hidden' name='" + idCampo + "' id='" + idCampo + "' value=''>" );
			select.append( "Etapa não encontrada. Contate o administrador." );
		}

		return select.toString();

	}

	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		AjaxXmlBuilder xmlRes = new AjaxXmlBuilder();
		request.setCharacterEncoding("iso-8859-1");
		String centroInformacao = request.getParameter( "centroInformacao" );
		String etapa = request.getParameter( "etapa" );
		String idCampo = request.getParameter( "idCampo" );
		String textoSelect = request.getParameter( "textoSelect" );
		String montarSelect =
				( request.getParameter( "montarSelect" ) != null ? request.getParameter( "montarSelect" ) : "" );

		// Verificar se a rotina deve gerar um componente select
		if ( !montarSelect.equals( "" ) ) {
			List<PessoaFisica> lista = PessoaFisica.findTecnicoByCentroInformacao( Integer.valueOf( centroInformacao ) );
			return this.montarDropDown( idCampo, textoSelect, lista, Integer.valueOf( etapa ) );
		} else {

			if ( centroInformacao != null && StringUtils.isNotEmpty( centroInformacao ) ) {
				List<PessoaFisica> tecnicos =
						PessoaFisica.findTecnicoByCentroInformacao( Integer.valueOf( centroInformacao ) );
				xmlRes.addItem( "", "" );
				for ( PessoaFisica t : tecnicos ) {
					xmlRes.addItem( t.getNome(), t.getPkPessoa().toString() );
				}
			}
			return xmlRes.toString();
		}
	}

}
