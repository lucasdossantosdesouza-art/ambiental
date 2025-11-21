
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.entity.PessoaEmpreendimento;
import br.gov.ms.imasul.siriema.entity.PessoaImovel;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.imasul.siriema.repository.PessoaRepository;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

/**
 *
 */
@Default
@Local(IPessoaBO.class)
@Stateless(name = "PessoaBO")
public class PessoaBO extends BaseBO<Pessoa> implements IPessoaBO {

	@EJB
	private IUsuarioBO usuarioBO;
	
	@Override
	public List<Pessoa> autoComplete(String numeroIdentificacao) throws Exception {
		if (numeroIdentificacao.length() > 0 && !numeroIdentificacao.equals("")) {
			List<Pessoa> listPessoa = new ArrayList<Pessoa>();
			
			listPessoa = dao.<Pessoa>runNamedQuery("PessoaFisica.findByDocumento")
										.setParam("documento", numeroIdentificacao)
											.getResultList();
		
			if (listPessoa != null && listPessoa.size() <= 0) {
				listPessoa = dao.<Pessoa>runNamedQuery("PessoaJuridica.findByDocumento")
											.setParam("documento", numeroIdentificacao)
												.getResultList();
			}
			return listPessoa;
		}
		return null;
	}

	/**
	 *
	 */
	@Override
	public List<PessoaImovel> getPessoaImoveis(Pessoa model) throws SGIException {
		try {
			return dao.<PessoaImovel> runNamedQuery("PessoaImovel.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<Imovel> getImoveis(Pessoa model) throws SGIException {
		try {
			return dao.<Imovel> runNamedQuery("Imovel.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deletePessoaImoveis(Pessoa model) throws SGIException {
		try {
			dao.deleteCollection(model, PessoaImovel.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPessoaImoveis().clear();
	}

	/**
	 *
	 */
	@Override
	public void insertPessoaImoveis(Pessoa model, List<PessoaImovel> list) throws SGIException {
		deletePessoaImoveis(model);

		for (PessoaImovel item : list) {
			item.setPessoa(model);
	        if (!model.getPessoaImoveis().contains(item)) {
	        	model.getPessoaImoveis().add(item);
	        }
		}
		if (model.getPessoaImoveis().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 *
	 */
	@Override
	public List<PessoaEmpreendimento> getPessoaEmpreendimentos(Pessoa model) throws SGIException {
		try {
			return dao.<PessoaEmpreendimento> runNamedQuery("PessoaEmpreendimento.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deletePessoaEmpreendimentos(Pessoa model) throws SGIException {
		try {
			dao.deleteCollection(model, PessoaEmpreendimento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPessoaEmpreendimentos().clear();
	}

	/**
	 *
	 */
	@Override
	public void insertPessoaEmpreendimentos(Pessoa model, List<PessoaEmpreendimento> list) throws SGIException {
		deletePessoaEmpreendimentos(model);

		for (PessoaEmpreendimento item : list) {
			item.setPessoa(model);
	        if (!model.getPessoaEmpreendimentos().contains(item)) {
	        	model.getPessoaEmpreendimentos().add(item);
	        }
		}
		if (model.getPessoaEmpreendimentos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 *
	 */
	@Override
	public List<PessoaRamoAtividade> getPessoaRamoAtividades(Pessoa model) throws SGIException {
		try {
			return dao.<PessoaRamoAtividade> runNamedQuery("PessoaRamoAtividade.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deletePessoaRamoAtividades(Pessoa model) throws SGIException {
		try {
			dao.deleteCollection(model, PessoaRamoAtividade.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPessoaRamoAtividades().clear();
	}

	/**
	 *
	 */
	@Override
	public void insertPessoaRamoAtividades(Pessoa model, List<PessoaRamoAtividade> list) throws SGIException {
		if (list == null || list.isEmpty()) {
			throw new SGIErrorException("Informe pelo menos um Ramo de Atividade.");
		}

		deletePessoaRamoAtividades(model);

		for (PessoaRamoAtividade item : list) {
			item.setPessoa(model);
	        if (!model.getPessoaRamoAtividades().contains(item)) {
	        	model.getPessoaRamoAtividades().add(item);
	        }
		}
	}

	public void sendMailGrf(String nome, String pessoaId) throws SGIInfoException{
		if(nome == null || nome.isEmpty()){
			throw new SGIInfoException("Nome inválido!");
		}
		if(pessoaId == null || pessoaId.isEmpty()){
			throw new SGIInfoException("Identificação da pessoa inválida!");
		}
		try{
			FacesContext facesContext = FacesContext.getCurrentInstance();
			XSendMail mail = new XSendMail();
			//Variáveis do template
			String template = ((HttpSession)facesContext.getExternalContext().getSession(true)).getServletContext().getContextPath() + "/" + XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.GRF");//+  "public/email/declaracaouso/declaracaoAceite.html";
			String messageTemplate = XMail.generateTemplate(template, XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NAME", nome);
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
			map.put("PESSOA.ID",  pessoaId);
			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			mail.addEmail(XContext.VariableModule.getVariableByName("FLORESTAL.EMAIL.GRF"));//grf_dof@hotmail.com
			mail.setSubject("IMASUL - Novo Cadastro no SIRIEMA");
			mail.setMessage(messageBody);
			mail.send();
		}catch (Exception e) {
			e.printStackTrace();
			throw new SGIInfoException("Falha no envio do email, favor contactar ÓRGÃO AMBIENTAL.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public Pessoa save(Pessoa model,
		List<PessoaImovel> pessoaImoveis,
		List<PessoaEmpreendimento> pessoaEmpreendimentos,
		List<PessoaRamoAtividade> pessoaRamoAtividades) throws SGIException {
		try {
			model = super.save(model);

			insertPessoaImoveis(model, pessoaImoveis);

			insertPessoaEmpreendimentos(model, pessoaEmpreendimentos);

			insertPessoaRamoAtividades(model, pessoaRamoAtividades);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IPessoaBO#getPessoaByUsuarioID(br.gov.ms.imasul.siriema.entity.Usuario)
	 */
	@Override
	public Pessoa getPessoaByUsuarioID(Usuario usuario) throws SGIException {
		try {
			return dao.<Pessoa> runNamedQuery("Pessoa.findPessaoByUsuarioID")
						.setParam("usuarioId", usuario.getId()).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Pessoa getPessoaByUsuario(Usuario usuario) throws SGIException {
		try {
			return dao.<Pessoa> runNamedQuery("Pessoa.findPessaoByUsuario")
						.setParam("usuario", usuario)
							.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<PessoaAlteracaoCadastral> getPessoaAlteracaoCadastrais(Pessoa model) throws SGIException {
		try {
			return dao.<PessoaAlteracaoCadastral> runNamedQuery("PessoaAlteracaoCadastral.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<PessoaDocumento> getPessoaDocumentos(Pessoa model) throws SGIException {
		try {
			return dao.<PessoaDocumento> runNamedQuery("PessoaDocumento.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentos(Pessoa model) throws SGIException {
		try {
			List<Documento> pairs = new ArrayList<Documento>();
			for (PessoaDocumento item : getPessoaDocumentos(model)) {
				pairs.add(item.getDocumento());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<RelacaoPessoa> getRelacaoPessoas(Pessoa model) throws SGIException {
		return new PessoaRepository(dao.getEntityManager()).getRelacaoPessoas(model);
	}

	/**
	 * 
	 */
	@Override
	public List<RelacaoPessoa> getRelacaoPessoaByPessoaAndTipoProcurador(Pessoa model) throws SGIException {
		try {
			return dao.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByPessoaAndTipoRelacao")
						.setParam("pessoa", model)
						.setParam("tipoRelacaoPessoa", EnumSet.of(TipoRelacaoPessoa.PROCURADOR))
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
		
	/**
	 * 
	 */
	@Override
	public List<RelacaoPessoa> getRelacaoPessoaByPessoaAndTipoRelacao(Pessoa model, TipoRelacaoPessoa tipoRelacaoPessoa) throws SGIException {
		try {
			return dao.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByPessoaAndTipoRelacao")
					.setParam("pessoa", model)
					.setParam("tipoRelacaoPessoa", EnumSet.of(tipoRelacaoPessoa))
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

    @Override
    public List<RelacaoPessoa> getRelacaoPessoaByPessoaAndTiposRelacao(Pessoa model, EnumSet<TipoRelacaoPessoa> tipoRelacaoPessoa) throws SGIException {
        try {
            return dao.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByPessoaAndTipoRelacao")
                    .setParam("pessoa", model)
                    .setParam("tipoRelacaoPessoa", tipoRelacaoPessoa)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }
	
	@Override
	public void deleteParticipes(Pessoa procurador, Pessoa Requerente){
		List<ProcessoAdministrativoParticipe> list = this.listParticipes(procurador, Requerente);
		for(ProcessoAdministrativoParticipe participe: list){
			dao.delete(participe);
		}
	}
	
	private List<ProcessoAdministrativoParticipe> listParticipes(Pessoa procurador, Pessoa Requerente){
		try{
			return dao.<ProcessoAdministrativoParticipe> runNamedQuery("ProcessoAdministrativoParticipe.findAllByProcuradorAndRequerente")
					.setParam("procurador", procurador)
					.setParam("requerente", Requerente)
					.getResultList();
		}catch(Exception e){
			throw new SGIException(e.getMessage(),SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Pessoa findByDocumento(String documento) throws SGIException {
		return new PessoaRepository(dao.getEntityManager()).findByDocumento(documento);
	}
	
	@Override
	public List<Pessoa> getRepresentantes(Pessoa pessoa) throws SGIException {
		try {
			List<Pessoa> representantes = new ArrayList<Pessoa>();
			List<RelacaoPessoa> list = getRelacaoPessoas(pessoa);
			for (RelacaoPessoa relacaoPessoa : list) {
				representantes.add(relacaoPessoa.getRepresentante());
			}
			return representantes;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Pessoa> getRepresentantesByTipoRelacao(Pessoa model, TipoRelacaoPessoa tipoRelacaoPessoa) throws SGIException {
		try {
			List<Pessoa> representantes = new ArrayList<Pessoa>();
			for (RelacaoPessoa relacaoPessoa : getRelacaoPessoaByPessoaAndTipoRelacao(model, tipoRelacaoPessoa)) {
				representantes.add(relacaoPessoa.getRepresentante());
			}
			return representantes;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

    @Override
    public List<Pessoa> getRepresentantesByTiposRelacao(Pessoa model, EnumSet<TipoRelacaoPessoa> tipoRelacaoPessoa) throws SGIException {
        try {
            List<Pessoa> representantes = new ArrayList<Pessoa>();
            for (RelacaoPessoa relacaoPessoa : getRelacaoPessoaByPessoaAndTiposRelacao(model, tipoRelacaoPessoa)) {
                representantes.add(relacaoPessoa.getRepresentante());
            }
            return representantes;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }
	
	@Override
	public List<Pessoa> getProcuradores(Pessoa model) throws SGIException {
		try {
			List<Pessoa> procuradores = new ArrayList<Pessoa>();
			for (RelacaoPessoa relacaoPessoa : getRelacaoPessoaByPessoaAndTipoRelacao(model, TipoRelacaoPessoa.PROCURADOR)) {
				procuradores.add(relacaoPessoa.getRepresentante());
			}
			return procuradores;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<PessoaDocumento> getDocumentosAtuais(Pessoa pessoa){
		try {
			return dao.<PessoaDocumento> runNamedQuery("PessoaDocumento.findAtuaisByPessoa")
											.setParam("pessoa", pessoa)
												.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Pessoa> findAllPessoaByProcurador(Pessoa pessoa) throws SGIException{
		try {
			return dao.<Pessoa> runNamedQuery("RelacaoPessoa.findAllPessoaByProcurador")
											.setParam("procurador", pessoa)
												.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<RelacaoPessoa> getRelacaoPessoaByRepresentanteAndRepresentados(Pessoa pessoa, List<PessoaJuridica> pessoasJuridica) throws SGIException{
		try {
			return dao.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByRepresentanteAndRepresentados")
					.setParam("procurador", pessoa)
					.setParam("representados", pessoasJuridica)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}