package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.com.nexen.xfweb.exception.EncryptException;
import br.com.nexen.xfweb.model.User;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

/**
 *
 */
@Local
public interface IUsuarioBO extends IBaseBO<Usuario> {

	public void alterarSenha(Usuario usuario, String senhaNova,
			String senhaAntiga) throws SGIException, EncryptException;

	public Usuario findByLogin(String login) throws SGIException;

	public List<Usuario> findAllByActive(Integer active) throws SGIException;

	public void sendMail(Usuario model) throws SGIInfoException;

	public void reenviaSenha(Usuario model) throws SGIInfoException;

	public Usuario findByUser(User user) throws SGIErrorException;

	public void evictUsuarioCache(Object primaryKey) throws SGIException;

	public void evictUserCache(Object primaryKey);

	public Usuario setupUsuarioPessoa(Pessoa pessoa) throws SGIException;

	public void updateUsuarioPessoa(Pessoa pessoa, Usuario usuario) throws SGIException;

	public void confirmaEnvioSenha(Usuario model, Pessoa pessoa) throws SGIInfoException;

	public String geraMD5(Usuario model);

	public Pessoa findPessoaByUsuario(Usuario usuario) throws SGIErrorException;

	public PessoaFisica findPessoaFisicaByUsuario(Usuario usuario) throws SGIErrorException;
}