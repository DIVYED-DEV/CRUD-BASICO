
package ui;

import javax.swing.*;
import java.awt.*;

public class TelaInicial {

    public TelaInicial() {

        UIManager.put("OptionPane.background", new Color(240, 248, 255));
        UIManager.put("Panel.background", new Color(240, 248, 255));

        String[] opcoes = {"Cadastrar Cliente", "Consultar Clientes", "Atualizar/Excluir", "Sair"};

        int escolha = JOptionPane.showOptionDialog(
                null,
                "Selecione uma ação",
                "Menu Clientes",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        switch (escolha) {
            case 0 -> new TelaCadastro();
            case 1 -> new TelaConsulta();
            case 2 -> new TelaAtualizarExcluir();
            default -> System.exit(0);
        }
    }
}
