package br.gov.ms.imasul.siriema.util;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import br.com.nexen.florestal.util.ValidaCpfCnpjUtil;
import br.com.nordestefomento.jrimum.bopepo.campolivre.guia.CampoLivre;
import br.com.nordestefomento.jrimum.bopepo.guia.BancoSuportado;
import br.com.nordestefomento.jrimum.bopepo.guia.Guia;
import br.com.nordestefomento.jrimum.bopepo.view.guia.GuiaViewer;
import br.com.nordestefomento.jrimum.domkee.comum.pessoa.id.cprf.CPF;
import br.com.nordestefomento.jrimum.domkee.financeiro.banco.febraban.guia.Arrecadacao;
import br.com.nordestefomento.jrimum.domkee.financeiro.banco.febraban.guia.Contribuinte;
import br.com.nordestefomento.jrimum.domkee.financeiro.banco.febraban.guia.Convenio;
import br.com.nordestefomento.jrimum.domkee.financeiro.banco.febraban.guia.OrgaoRecebedor;
import br.com.nordestefomento.jrimum.domkee.financeiro.banco.febraban.guia.TipoSeguimento;
import br.com.nordestefomento.jrimum.domkee.financeiro.banco.febraban.guia.TipoValorReferencia;
import br.com.nordestefomento.jrimum.utilix.DateUtil;
import br.com.nordestefomento.jrimum.utilix.Field;
import br.com.nordestefomento.jrimum.utilix.Filler;
import br.com.nordestefomento.jrimum.utilix.ObjectUtil;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;

public class BoletoUtil {
	 
	private URL getTemplatePath() {
		return this.getClass().getResource("/assets/templates/GuiaTemplateImasul.pdf");
	}
	public byte[] gerarGuia(Boleto boleto) throws IOException, URISyntaxException {

		Image imageOrgaoRecebedor = null;
		// Image imageOrgaoRecebedor = ImageIO.read(new
		// File("C:\\Projetos\\Estudos\\Bopepo-0.3-Litio-GeracaoGuia-VersaoAvaliacao-2010-09-17\\img\\001.png"));
		// Linux: imageOrgaoRecebedor = ImageIO.read(new
		// File("/home/user/JRiLogo.png"));
		// Windows: imageOrgaoRecebedor = ImageIO.read(new
		// File("C:/JRiLogo.png"));

		File templatePersonalizado = new File(getTemplatePath().toURI());
		// Linux: templatePersonalizado = new
		// File("/home/user/MeuTemplate.pdf");
		// Windows:templatePersonalizado = new File("C:/MeuTemplate.pdf");

		/*
		 * ====================================== Informando os dados do
		 * contribuinte ======================================
		 */
		
		CPF cpf = null;
		Pessoa pessoa = boleto.getPessoa();
		
		if ((pessoa instanceof PessoaFisica)
				&& ((PessoaFisica) pessoa).getCpf() == null) {
			cpf = new CPF("000.000.000-00");
		} else {
			cpf = new CPF(pessoa.getNumeroIdentificacao());
		}		
		
		Contribuinte contribuinte = new Contribuinte(boleto.getPessoa().getNomePessoa(), cpf);

		/*
		 * Informando os dados do orgao/empresa recebedor
		 */
		OrgaoRecebedor orgaoRecebedor = new OrgaoRecebedor("ÓRGÃO AMBIENTAL", "01.692.011/0001-42", TipoSeguimento.ORGAOS_GOVERNAMENTAIS, "0169",
				OrgaoRecebedor.TipoIdentificacao.CODIGO_FEBRABAM);
		// Se houver uma imagem(Ex: logo) do órgão recebedor...
		if (ObjectUtil.isNotNull(imageOrgaoRecebedor)) {
			orgaoRecebedor.setImgLogo(imageOrgaoRecebedor);
		}

		/*
		 * Informando os dados do convênio 
		 */
		Convenio convenio = new Convenio(BancoSuportado.BANCO_DO_BRASIL.create(), 92818);

		/*
		 * ====================================== Informando dados da
		 * Arrecadação ======================================
		 */
		Arrecadacao arrecadacao = new Arrecadacao(convenio, orgaoRecebedor, contribuinte);
		arrecadacao.setTitulo("GUIA DE RECOLHIMENTO");
		arrecadacao.setDescricao(boleto.getTipoArrecadacaoBoleto().getNome());

		arrecadacao.setNossoNumero(String.valueOf(boleto.getId()));
		arrecadacao.setValorDocumento(BigDecimal.valueOf(boleto.getValorReal()));
		arrecadacao.setTipoValorReferencia(TipoValorReferencia.VALOR_COBRADO_EM_REAL_COM_DV_MODULO_10);
		arrecadacao.setDataDoDocumento(boleto.getDataEmissao());
		arrecadacao.setDataDoVencimento(boleto.getDataVencimento());
		String numeroProcesso = "";
		String empreendimento = "";
		if(boleto.getProcesso()!=null){

			numeroProcesso = boleto.getProcesso().getNumero();
			empreendimento = boleto.getProcesso().getEmpreendimento().getNome();
		} else {
			numeroProcesso = boleto.getNumeroProcesso();
			empreendimento = boleto.getEmpreendimento();
		}
		String endereco = pessoa.getEndereco();
		String municipio = (pessoa.getMunicipio() != null ? pessoa.getMunicipio().getNome() : "nomeCidade()");//pessoa.getNomeCidade());
		String uf = (pessoa.getEstado() != null ? pessoa.getEstado().getUf() : pessoa.getProvincia());
		String informacoesComplementares = boleto.getObservacao();
		String nossoNumero = arrecadacao.getNossoNumero();
		String titulo = arrecadacao.getTitulo();
		String tipoArrecadacao = arrecadacao.getDescricao();
		String nomeContribuinte = arrecadacao.getContribuinte().getNome();
		String identificacaoContribuinte = arrecadacao.getContribuinte().getCPF().getCodigoFormatadoSemPontuacao();
		identificacaoContribuinte=ValidaCpfCnpjUtil.adicionaMascaraCpfCnpj(identificacaoContribuinte);
		Date dtDoc = arrecadacao.getDataDoDocumento();
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataDoDocumento = dfDate.format(dtDoc);

		// Criando o campo livre com o codigo da febrabam para o ÓRGÃO AMBIENTAL
		CampoLivreCodigoFEBRABAM campoLivre = new CampoLivreCodigoFEBRABAM(arrecadacao);

		/*
		 * ====================================== Informando dados da Guia
		 * ======================================
		 */

		// Ao instanciar a guia, informasse a arrecadacao e o campo livre "X".
		Guia guia = new Guia(arrecadacao, campoLivre);
		guia.setInstrucaoAoCaixa1(boleto.getObservacao());

		// List vias = new ArrayList<Guia>(3);
		// vias.add(guia);
		// vias.add(guia);
		// vias.add(guia);

		// GuiaViewer é o responsável por prover uma visualização da guia.
		GuiaViewer guiaViewer = new GuiaViewer(guia);

		// Se houver um template personalizado, com campos extras, novas
		// informações podem
		// ser adicionadas.
		if (ObjectUtil.isNotNull(templatePersonalizado)) {
			guia.addTextosExtras("txtNossoNumero1", nossoNumero);
			guia.addTextosExtras("txtNossoNumero2", nossoNumero);
			guia.addTextosExtras("txtNumeroProcesso1", numeroProcesso);
			guia.addTextosExtras("txtNumeroProcesso2", numeroProcesso);
			guia.addTextosExtras("txtNumeroProcesso3", numeroProcesso);
			guia.addTextosExtras("txtInstrucaoAoCaixa1", informacoesComplementares);
			guia.addTextosExtras("txtInstrucaoAoCaixa2", informacoesComplementares);
			guia.addTextosExtras("txtEndereco", endereco);
			guia.addTextosExtras("txtEndereco2", endereco);
			guia.addTextosExtras("txtMunicipio", municipio);
			guia.addTextosExtras("txtMunicipio2", municipio);
			guia.addTextosExtras("txtMunicipio3", municipio);
			guia.addTextosExtras("txtUF", uf);
			guia.addTextosExtras("txtUF2", uf);
			guia.addTextosExtras("txtUF3", uf);
			guia.addTextosExtras("txtDataDocumento2", dataDoDocumento);
			guia.addTextosExtras("txtDataDocumento3", dataDoDocumento);
			guia.addTextosExtras("txtTipoArrecadacao1", tipoArrecadacao);
			guia.addTextosExtras("txtTipoArrecadacao2", tipoArrecadacao);
			guia.addTextosExtras("txtTipoArrecadacao3", tipoArrecadacao);
			guia.addTextosExtras("txtContribuinteNome2", nomeContribuinte);
			guia.addTextosExtras("txtContribuinteNome3", nomeContribuinte);
			guia.addTextosExtras("txtContribuinteCPF1", identificacaoContribuinte);
			guia.addTextosExtras("txtContribuinteCPF2", identificacaoContribuinte);
			guia.addTextosExtras("txtContribuinteCPF3", identificacaoContribuinte);
			guia.addTextosExtras("txtTitulo2", titulo);
			guia.addTextosExtras("txtTitulo3", titulo);
			guia.addTextosExtras("txtEmpreendimento1", empreendimento);
			guia.addTextosExtras("txtEmpreendimento2", empreendimento);
			guia.addTextosExtras("txtEmpreendimento3", empreendimento);

			guiaViewer.setTemplate(templatePersonalizado);
		}

		return guiaViewer.getPdfAsByteArray();

	}

	/**
	 * Classe interna para implementação de um campo livre especifico para o
	 * caso do tipo de identificacao ser composto por 4 digitos
	 */
	private static class CampoLivreCodigoFEBRABAM implements CampoLivre {
		private static final long serialVersionUID = -8431518866602113511L;
		private final Arrecadacao arrecadacao;

		public CampoLivreCodigoFEBRABAM(Arrecadacao arrecadacao) {
			this.arrecadacao = arrecadacao;
		}

		@Override
		public void read(String g) {
		}

		@Override
		public String write() {

			// Criando um campo com 8 caracteres, com zeros preenchendo espaços
			// vazios à esquerda, se existirem.
			String dataFormatadaYYYYMMDD = DateUtil.FORMAT_YYYYMMDD.format(arrecadacao.getDataDoVencimento());
			Field<String> fieldDataVencimento = new Field<String>(dataFormatadaYYYYMMDD, 8);

			// Criando um campo com 9 caracteres, com zeros preenchendo espaços
			// vazios à esquerda, se existirem.
			Field<String> fieldNossoNumero = new Field<String>(arrecadacao.getNossoNumero(), 17, Filler.ZERO_LEFT);

			// Retornando todos os campos concatenados, resultando assim no
			// CAMPO LIVRE.
			return fieldDataVencimento.write() + fieldNossoNumero.write();
		}

	}
}
