package model;

public abstract class Usuario {
	protected String nomeCompleto;
	protected final Integer ID;
	protected String email;
	protected String senha;
	protected Integer telefone;
	
	public Usuario(String nomeCompleto, Integer ID, String email, String senha, Integer telefone) {
		super();
		this.nomeCompleto = nomeCompleto;
		this.ID = ID;
		this.email = email;
		this.senha = senha;
		this.telefone = telefone;
	}

	private boolean validaLogin(String email, String senha) {
		return email.equals(this.email) && senha.equals(this.senha);
	}
	
	public void realizarLogin(String email, String senha) {
		validaLogin(senha, senha);
	}
	
	private void cadastrar() {
		
	}
	
	private void bloquearAcesso() {
	}
	
	public void recuperarSenha() {
	}
	
	
	
	public abstract void editarPerfil(Usuario user);

}
