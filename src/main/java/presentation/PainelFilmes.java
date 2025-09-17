package presentation;

import business.*;
import data.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.sql.*;

public class PainelFilmes extends JPanel
{
    private Sistema sistema = new Sistema();

    private final JPanel painelCadastrar = new JPanel();
    private final JPanel painelRemover = new JPanel();
    private final JPanel painelConsultar = new JPanel();
    private JComboBox<Filme> comboFilme = new JComboBox();
    private JComboBox<Filme> comboRemover = new JComboBox();

    public PainelFilmes()
    {
        setLayout(null);

        try
        {
            for(Filme filme : sistema.filmes())
            {
                comboFilme.addItem(filme);
                comboRemover.addItem(filme);
            }
        }

        catch(ClassNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        catch(SelectException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        /* Subpainel de cadastro */

        painelCadastrar.setBounds(45,45,230,320);
        painelCadastrar.setLayout(null);
        painelCadastrar.setBorder(BorderFactory.createTitledBorder(null, "Cadastro", TitledBorder.TOP, TitledBorder.CENTER));
        add(painelCadastrar);

        JLabel infoPesquisaBusca = new JLabel("Pesquisa");
        JTextField pesquisaBusca = new JTextField();
        JButton botaoBusca = new JButton("Buscar");
        JLabel infoNomeBusca = new JLabel("Nome");
        JTextField nomeBusca = new JTextField();
        JLabel infoAnoBusca = new JLabel("Ano");
        JTextField anoBusca = new JTextField();
        JLabel infoRanqueBusca = new JLabel("Ranque");
        JTextField ranqueBusca = new JTextField();
        JLabel infoElencoBusca = new JLabel("Elenco");
        JTextArea elencoBusca = new JTextArea();
        JScrollPane scrollBusca = new JScrollPane(elencoBusca, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        JButton botaoCadastrar = new JButton("Cadastrar");

        infoPesquisaBusca.setBounds(25,25,185,20);
        pesquisaBusca.setBounds(25,45,90,20);
        botaoBusca.setBounds(120,45,90,20);
        infoNomeBusca.setBounds(25,75,185,20);
        nomeBusca.setBounds(25,95,185,20);
        infoAnoBusca.setBounds(25,125,90,20);
        anoBusca.setBounds(25,145,90,20);
        infoRanqueBusca.setBounds(120,125,90,20);
        ranqueBusca.setBounds(120,145,90,20);
        infoElencoBusca.setBounds(25,175,185,20);
        scrollBusca.setBounds(25,195,185,65);
        botaoCadastrar.setBounds(25,275,185,25);

        nomeBusca.setEditable(false);
        anoBusca.setEditable(false);
        ranqueBusca.setEditable(false);
        elencoBusca.setEditable(false);
        elencoBusca.setBorder(null);
        elencoBusca.setBackground(nomeBusca.getBackground());
        elencoBusca.setLineWrap(true);
        elencoBusca.setWrapStyleWord(true);
        scrollBusca.setBorder(nomeBusca.getBorder());
        scrollBusca.setBackground(nomeBusca.getBackground());

        painelCadastrar.add(infoPesquisaBusca);
        painelCadastrar.add(pesquisaBusca);
        painelCadastrar.add(botaoBusca);
        painelCadastrar.add(infoNomeBusca);
        painelCadastrar.add(nomeBusca);
        painelCadastrar.add(infoAnoBusca);
        painelCadastrar.add(anoBusca);
        painelCadastrar.add(infoRanqueBusca);
        painelCadastrar.add(ranqueBusca);
        painelCadastrar.add(infoElencoBusca);
        painelCadastrar.add(scrollBusca);
        painelCadastrar.add(botaoCadastrar);

        botaoBusca.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    nomeBusca.setText("");
                    anoBusca.setText("");
                    ranqueBusca.setText("");
                    elencoBusca.setText("");

                    if(pesquisaBusca.getText().length() > 0)
                    {
                        Filme filme = sistema.novoFilme(pesquisaBusca.getText());

                        if(filme != null)
                        {
                            nomeBusca.setText(filme.getNome());
                            anoBusca.setText(String.valueOf(filme.getAno()));
                            ranqueBusca.setText(String.valueOf(filme.getRanque()));
                            elencoBusca.setText(filme.elencoToString());
                            elencoBusca.setCaretPosition(0);
                        }

                        else
                        {
                            JOptionPane.showMessageDialog(null, "Filme não encontrado", "Erro", JOptionPane.ERROR_MESSAGE);
                        }
                    }

                    else
                    {
                        JOptionPane.showMessageDialog(null, "Filme não encontrado", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }

                catch(ClassNotFoundException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch(SelectException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch(SQLException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch (InsertException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch (RegisteredException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        botaoCadastrar.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    if(nomeBusca.getText().length() > 0)
                    {
                        Filme filme = sistema.novoFilme(nomeBusca.getText());
                        sistema.insert(filme);
                        comboFilme.addItem(filme);
                        comboRemover.addItem(filme);

                        pesquisaBusca.setText("");
                        nomeBusca.setText("");
                        anoBusca.setText("");
                        ranqueBusca.setText("");
                        elencoBusca.setText("");

                        JOptionPane.showMessageDialog(null, "Filme cadastrado!", "Sucesso", JOptionPane.PLAIN_MESSAGE);
                    }

                    else
                    {
                        JOptionPane.showMessageDialog(null, "Nenhum filme selecionado", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }

                catch(ClassNotFoundException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch(InsertException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch(SelectException ex)

                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch(SQLException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }

                catch(RegisteredException ex)
                {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        /* Subpainel de edição */

        painelConsultar.setBounds(320,45,230,320);
        painelConsultar.setLayout(null);
        painelConsultar.setBorder(BorderFactory.createTitledBorder(null, "Consulta", TitledBorder.TOP, TitledBorder.CENTER));
        add(painelConsultar);

        JLabel infoPesquisaConsulta = new JLabel("Filmes");
        JLabel infoNomeConsulta = new JLabel("Nome");
        JTextField nomeConsulta = new JTextField();
        JLabel infoAnoConsulta = new JLabel("Ano");
        JTextField anoConsulta = new JTextField();
        JLabel infoRanqueConsulta = new JLabel("Ranque");
        JTextField ranqueConsulta = new JTextField();
        JLabel infoElencoConsulta = new JLabel("Elenco");
        JTextArea elencoConsulta = new JTextArea();
        JScrollPane scrollConsulta = new JScrollPane(elencoConsulta, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        JButton botaoAlterar = new JButton("Alterar");

        infoPesquisaConsulta.setBounds(25,25,185,20);
        comboFilme.setBounds(25,45,185,20);
        infoNomeConsulta.setBounds(25,75,185,20);
        nomeConsulta.setBounds(25,95,185,20);
        infoAnoConsulta.setBounds(25,125,90,20);
        anoConsulta.setBounds(25,145,90,20);
        infoRanqueConsulta.setBounds(120,125,90,20);
        ranqueConsulta.setBounds(120,145,90,20);
        infoElencoConsulta.setBounds(25,175,185,20);
        scrollConsulta.setBounds(25,195,185,65);
        botaoAlterar.setBounds(25,275,185,25);

        JTextField aux = new JTextField();
        aux.setEditable(false);

        elencoConsulta.setBorder(null);
        elencoConsulta.setBackground(aux.getBackground());
        elencoConsulta.setLineWrap(true);
        elencoConsulta.setWrapStyleWord(true);
        elencoConsulta.setEditable(false);
        scrollConsulta.setBackground(aux.getBackground());
        scrollConsulta.setBorder(nomeConsulta.getBorder());

        painelConsultar.add(infoPesquisaConsulta);
        painelConsultar.add(comboFilme);
        painelConsultar.add(infoNomeConsulta);
        painelConsultar.add(nomeConsulta);
        painelConsultar.add(infoAnoConsulta);
        painelConsultar.add(anoConsulta);
        painelConsultar.add(infoRanqueConsulta);
        painelConsultar.add(ranqueConsulta);
        painelConsultar.add(infoElencoConsulta);
        painelConsultar.add(scrollConsulta);
        painelConsultar.add(botaoAlterar);

        comboFilme.addPopupMenuListener(new PopupMenuListener()
        {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e)
            {

            }

            public void popupMenuWillBecomeInvisible(PopupMenuEvent e)
            {
                if(comboFilme.getItemCount() > 0)
                {
                    Filme filmeConsulta = (Filme) comboFilme.getSelectedItem();

                    nomeConsulta.setText(filmeConsulta.getNome());
                    anoConsulta.setText(String.valueOf(filmeConsulta.getAno()));
                    ranqueConsulta.setText(String.valueOf(filmeConsulta.getRanque()));
                    elencoConsulta.setText(filmeConsulta.elencoToString());
                    elencoConsulta.setCaretPosition(0);
                }
            }

            public void popupMenuCanceled(PopupMenuEvent e)
            {

            }
        });

        anoConsulta.addKeyListener(new KeyAdapter()
        {
            public void keyTyped(KeyEvent evt)
            {
                if(!Character.isDigit(evt.getKeyChar()) || anoConsulta.getText().length() > 3)
                {
                    evt.consume();
                }
            }
        });

        ranqueConsulta.addKeyListener(new KeyAdapter()
        {
            public void keyTyped(KeyEvent evt)
            {
                if(!Character.isDigit(evt.getKeyChar()))
                {
                    evt.consume();
                }
            }
        });

        botaoAlterar.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                if(nomeConsulta.getText().length() > 0 && anoConsulta.getText().length() == 4 && ranqueConsulta.getText().length() > 0)
                {
                    Filme filme = (Filme) comboFilme.getSelectedItem();

                    filme.setNome(nomeConsulta.getText());
                    filme.setAno(Integer.parseInt(anoConsulta.getText()));
                    filme.setRanque(Integer.parseInt((ranqueConsulta.getText())));

                    try
                    {
                        sistema.update(filme);
                        JOptionPane.showMessageDialog(null, "Filme alterado!", "Sucesso", JOptionPane.PLAIN_MESSAGE);
                    }

                    catch(ClassNotFoundException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    catch(UpdateException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    catch(SelectException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    catch(SQLException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }

                else
                {
                    JOptionPane.showMessageDialog(null, "Campos preenchidos incorretamente", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        /* Subpainel de remoção */

        painelRemover.setBounds(45,410,505,80);
        painelRemover.setLayout(null);
        painelRemover.setBorder(BorderFactory.createTitledBorder(null, "Remoção", TitledBorder.TOP, TitledBorder.CENTER));
        add(painelRemover);

        JButton botaoRemover = new JButton("Remover");

        comboRemover.setBounds(25, 30, 190, 20);
        botaoRemover.setBounds(300, 30, 190, 20);

        painelRemover.add(comboRemover);
        painelRemover.add(botaoRemover);

        botaoRemover.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                Filme filme = (Filme) comboRemover.getSelectedItem();

                if(filme != null)
                {
                    try
                    {
                        sistema.delete(filme);
                        comboFilme.removeItem(filme);
                        comboRemover.removeItem(filme);
                        JOptionPane.showMessageDialog(null, "Filme removido!", "Sucesso", JOptionPane.PLAIN_MESSAGE);

                        nomeConsulta.setText("");
                        anoConsulta.setText("");
                        ranqueConsulta.setText("");
                        elencoConsulta.setText("");
                    }

                    catch(ClassNotFoundException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    catch(DeleteException ex)

                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    catch(SelectException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    catch(SQLException ex)
                    {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }

                else
                {
                    JOptionPane.showMessageDialog(null, "Nenhum filme selecionado", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void atualizar()
    {
        comboFilme.removeAllItems();
        comboRemover.removeAllItems();

        try
        {
            for(Filme filme : sistema.filmes())
            {
                comboFilme.addItem(filme);
                comboRemover.addItem(filme);
            }
        }

        catch(ClassNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        catch(SelectException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        catch(SQLException e)
        {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
