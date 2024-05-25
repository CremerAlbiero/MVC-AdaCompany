package model;

import java.io.Serializable;

import dao.UsuarioDAO;
import dao.exceptions.ExceptionDAO;

public abstract class Usuario implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String nomeCompleto;
	protected final Integer ID;
	protected String email;
	protected String senha;
	protected String telefone;
	protected boolean acessoBloqueado;
	protected static Usuario usuarioLogado; // Referência ao usuário logado p instanciar em orcamento.
	
	
	public Usuario() {
		this.ID = null;
		//apenas para teste em orcamento
	}

	public Usuario(String nomeCompleto, Integer ID, String email, String senha, String telefone) {
		this.nomeCompleto = nomeCompleto;
		this.ID = ID;
		this.email = email;
		this.senha = senha;
		this.telefone = telefone;
	}
	//metodos de login devem acessar BD. 

	private boolean validaLogin(String email, String senha) {// autenticar
		return email.equals(this.email) && senha.equals(this.senha);
	}

	public void realizarLogin(String email, String senha) {
		Usuario usuario = this;
		if (usuario.validaLogin(email, senha)) {
			usuarioLogado = usuario;
			return;
		}
		usuarioLogado = null; // Se não encontrar nenhum usuário no BD.
	}
	
	public static Usuario getUsuarioLogado() {
		return usuarioLogado; //mudar e criar classe Login.
	}

	public static void logout() {
		usuarioLogado = null;
	}

	public void cadastrar(Usuario user) throws ExceptionDAO {
		new UsuarioDAO().cadastrarUsuario(user); //salva no BD.
	}

	public void bloquearAcesso() {
		this.acessoBloqueado = true;
	}
	
	public void desbloquearAcesso() {
		this.acessoBloqueado = false;
	}

	public void recuperarSenha() {
	}

	public abstract void editarPerfil(Usuario user);

	
	
	// ===== getters setters =====
	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public Integer getID() {
		return this.ID;
	}

}
