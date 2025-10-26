package br.exemplo.atividade;
import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
public class AuthService {
	  // Objetos das bibliotecas para usar em todos os métodos
	private final EmailValidator emailValidator;
	 private final BCryptPasswordEncoder passwordEncoder;
	 // Construtor inicializa essas bibliotecas
	public AuthService() {
		 this.emailValidator = EmailValidator.getInstance();
	     this.passwordEncoder = new BCryptPasswordEncoder();
	}
	 // Verifica se o email está no formato correto
	 public boolean isEmailValido(String email) {
	        if (email == null || email.trim().isEmpty()) {
	            return false;
	        }
	        return emailValidator.isValid(email);
	    }
	 
	 // Cria um hash seguro da senha usando BCrypt
	    public String hashSenha(String senha) {
	        if (senha == null || senha.trim().isEmpty()) {
	            throw new IllegalArgumentException("Senha não pode ser nula ou vazia");
	        }
	        return passwordEncoder.encode(senha);
	    }
	    
	    // Confere se a senha em texto corresponde ao hash salvo
	    public boolean confereSenha(String senhaPlana, String hashArmazenado) {
	        if (senhaPlana == null || senhaPlana.trim().isEmpty() ||
	            hashArmazenado == null || hashArmazenado.trim().isEmpty()) {
	            return false;
	        }
	        return passwordEncoder.matches(senhaPlana, hashArmazenado);
	    }
}
