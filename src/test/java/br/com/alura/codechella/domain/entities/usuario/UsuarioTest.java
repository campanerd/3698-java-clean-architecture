package br.com.alura.codechella.domain.entities.usuario;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class UsuarioTest {
    @Test

    public void NaoDeveCriarUsuarioComCPFInvalido() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Usuario("12345678999",
                        "Jacque",
                        LocalDate.parse("1990-09-08"),
                        "email@email.com"));

    }

    @Test
    public void deveCriarUsuarioUsandoFabricDeUsuario() {
        FabricaDeUsuario fabrica = new FabricaDeUsuario();
        Usuario usuario = fabrica.comNomeCpfNascimento(
                "Emily Recife",
                "123.456.789-00",
                LocalDate.parse("1990-09-08"));

        Assertions.assertEquals("Emily Recife", usuario.getNome());

        usuario = fabrica.incluiEndereco("01001-000", 123, "Apto 101");

        Assertions.assertEquals("Apto 101", usuario.getEndereco().getComplemento());
    }

    @Test
    public void naoDeveCadastrarUsuarioComMenosDe18anos() {

        LocalDate dataNascimento = LocalDate.now().minusYears(17);

        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("123.456.789-00", "Ana Julia Sales", dataNascimento, "naju@example.com");
        });

        Assertions.assertEquals("Menor de idade nao cola aqui nao!", exception.getMessage());
    }
}
