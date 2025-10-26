package br.exemplo.atividade;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CadastroServiceTest {

    private AuthService authService;
    private CadastroService cadastroService;

    @BeforeEach
    void setUp() {
        // Cria instâncias antes de cada teste
        authService = new AuthService();
        cadastroService = new CadastroService(authService);
    }

    @Test
    void deveRetornarFalseParaEmailInvalido() {
        // Cadastrar com email inválido deve falhar
        assertFalse(cadastroService.cadastrar("emailinvalido@", "senha123"));
        assertFalse(cadastroService.cadastrar(null, "senha123"));
        assertFalse(cadastroService.cadastrar("", "senha123"));
    }

    @Test
    void deveRetornarTrueEHashNaoVazioParaEmailESenhaValidos() {
        // Cadastrar com email e senha válidos deve funcionar
        boolean resultado = cadastroService.cadastrar("usuario@teste.com", "senhaSegura123");
        assertTrue(resultado);

        // O hash gerado não deve ser nulo ou vazio
        String hash = authService.hashSenha("senhaSegura123");
        assertNotNull(hash);
        assertFalse(hash.isEmpty());
    }

    @Test
    void deveValidarEmailEConferirSenhaNoAuthService() {
        // Testa reuso do AuthService fora do cadastro

        assertTrue(authService.isEmailValido("exemplo@dominio.com"));
        assertFalse(authService.isEmailValido("invalido#email.com"));

        String pwd = "minhaSenha123!";
        String hash = authService.hashSenha(pwd);

        assertTrue(authService.confereSenha(pwd, hash));
        assertFalse(authService.confereSenha("senhaErrada", hash));
    }
}
