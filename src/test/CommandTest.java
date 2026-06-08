package test;

import main.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandTest {

    ControleRemoto controle;
    Luz luzSala;

    @BeforeEach
    void setUp() {
        controle = new ControleRemoto();
        luzSala = new Luz("Sala de Estar");
    }

    @Test
    void deveLigarLuz() {
        Comando ligarLuz = new LigarLuzComando(luzSala);
        controle.executarComando(ligarLuz);

        assertEquals("Luz acesa", luzSala.getStatus());
    }

    @Test
    void deveDesligarLuz() {
        Comando desligarLuz = new DesligarLuzComando(luzSala);
        controle.executarComando(desligarLuz);

        assertEquals("Luz apagada", luzSala.getStatus());
    }

    @Test
    void deveCancelarDesligamentoLuz() {
        Comando ligarLuz = new LigarLuzComando(luzSala);
        Comando desligarLuz = new DesligarLuzComando(luzSala);

        controle.executarComando(ligarLuz);
        controle.executarComando(desligarLuz);

        controle.cancelarUltimoComando();

        assertEquals("Luz acesa", luzSala.getStatus());
    }
}