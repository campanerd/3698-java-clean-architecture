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
}
