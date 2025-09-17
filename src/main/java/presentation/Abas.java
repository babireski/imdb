package presentation;

import javax.swing.*;
import javax.swing.event.*;

public class Abas extends JTabbedPane
{
    public Abas()
    {
        this.addTab("Atores", new PainelAtores());
        this.addTab("Filmes", new PainelFilmes());

        addChangeListener(new ChangeListener()
        {
            public void stateChanged(ChangeEvent e)
            {
                PainelAtores atores = (PainelAtores) getComponentAt(0);
                PainelFilmes filmes = (PainelFilmes) getComponentAt(1);
                atores.atualizar();
                filmes.atualizar();
            }
        });
    }
}
