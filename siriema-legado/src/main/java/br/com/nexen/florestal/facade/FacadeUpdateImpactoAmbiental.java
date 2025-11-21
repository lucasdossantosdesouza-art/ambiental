package br.com.nexen.florestal.facade;

import java.util.Map;

import br.com.nexen.florestal.model.ImpactoAmbiental;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateImpactoAmbiental extends FacadeUpdate{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
	
		ImpactoAmbiental ia = ImpactoAmbiental.findByPrimaryKey(facadeContext.getRequest().getXOId());
		Pessoa pessoa = Pessoa.findByUser(facadeContext.getRequest()
				.getLoginUser().getPkUser());
		if(!ia.getPessoa().getPkPessoa().equals(pessoa.getPkPessoa())){
			throw new FacadeInfoException("Apenas o técnico que cadastrou essa manifestação de impacto pode realizar alterações na mesma.");
		}
		
		FacadeValidaImpactoAmbiental facade = new FacadeValidaImpactoAmbiental();
		facade.execute(facadeContext);
		/**
		 * Garante valores NULL nos campos desmarcados por checkbox 
		 */
		Map<String, Object> fields = facadeContext.getFields();
		if(!fields.containsKey("questaoB3_1")){
			fields.put("questaoB3_1", 0.0d);
		}
		if(!fields.containsKey("questaoB3_2")){
			fields.put("questaoB3_2", 0.0d);
		}
		if(!fields.containsKey("questaoB3_3")){
			fields.put("questaoB3_3", 0.0d);
		}
		if(!fields.containsKey("questaoB3_4")){
			fields.put("questaoB3_4", 0.0d);
		}
		if(!fields.containsKey("questaoB3_5")){
			fields.put("questaoB3_5", 0.0d);
		}
		if(!fields.containsKey("questaoB3_6")){
			fields.put("questaoB3_6", 0.0d);
		}
		if(!fields.containsKey("questaoB4_1")){
			fields.put("questaoB4_1", 0.0d);
		}
		if(!fields.containsKey("questaoB4_2")){
			fields.put("questaoB4_2", 0.0d);
		}
		if(!fields.containsKey("questaoB4_3")){
			fields.put("questaoB4_3", 0.0d);
		}
		if(!fields.containsKey("questaoB4_4")){
			fields.put("questaoB4_4", 0.0d);
		}
		if(!fields.containsKey("questaoB4_5")){
			fields.put("questaoB4_5", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_1")){
			fields.put("questaoB5_1_1", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_2")){
			fields.put("questaoB5_1_2", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_3")){
			fields.put("questaoB5_1_3", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_4")){
			fields.put("questaoB5_1_4", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_5")){
			fields.put("questaoB5_1_5", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_6")){
			fields.put("questaoB5_1_6", 0.0d);
		}
		if(!fields.containsKey("questaoB5_1_7")){
			fields.put("questaoB5_1_7", 0.0d);
		}
		if(!fields.containsKey("questaoB5_2_1")){
			fields.put("questaoB5_2_1", 0.0d);
		}
		if(!fields.containsKey("questaoB5_2_2")){
			fields.put("questaoB5_2_2", 0.0d);
		}
		if(!fields.containsKey("questaoB5_2_3")){
			fields.put("questaoB5_2_3", 0.0d);
		}
		if(!fields.containsKey("questaoB5_2_4")){
			fields.put("questaoB5_2_4", 0.0d);
		}
		if(!fields.containsKey("questaoB5_2_5")){
			fields.put("questaoB5_2_5", 0.0d);
		}
		if(!fields.containsKey("questaoB5_2_6")){
			fields.put("questaoB5_2_6", 0.0d);
		}
		if(!fields.containsKey("questaoB6_1")){
			fields.put("questaoB6_1", 0.0d);
		}
		if(!fields.containsKey("questaoB6_2_1")){
			fields.put("questaoB6_2_1", 0.0d);
		}
		if(!fields.containsKey("questaoB6_2_2")){
			fields.put("questaoB6_2_2", 0.0d);
		}
		if(!fields.containsKey("questaoB6_2_3")){
			fields.put("questaoB6_2_3", 0.0d);
		}
		if(!fields.containsKey("questaoB6_2_4")){
			fields.put("questaoB6_2_4", 0.0d);
		}
		if(!fields.containsKey("questaoB6_2_5")){
			fields.put("questaoB6_2_5", 0.0d);
		}
		if(!fields.containsKey("questaoB6_2_6")){
			fields.put("questaoB6_2_6", 0.0d);
		}
		if(!fields.containsKey("questaoB6_3_1")){
			fields.put("questaoB6_3_1", 0.0d);
		}
		if(!fields.containsKey("questaoB6_3_2")){
			fields.put("questaoB6_3_2", 0.0d);
		}
		if(!fields.containsKey("questaoC1")){
			fields.put("questaoC1", 0.0d);
		}

	}
	

}
