package br.exemplo.atividade;

public class CadastroService {
    private final AuthService authService;

    // Injeta o AuthService via construtor
    public CadastroService(AuthService authService) {
        this.authService = authService;
    }

    public boolean cadastrar(String email, String senha) {
       
        if (!authService.isEmailValido(email)) {
            System.out.println("E-mail inválido");
            return false;
        }
        // Usa hash seguro ao invés do "hash caseiro"
        String hash = authService.hashSenha(senha);

        // salvar(email, hash) ...
        System.out.println("Usuário salvo com " + hash);
        return true;
    }
}
