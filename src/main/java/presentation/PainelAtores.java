package presentation;

import business.*;
import data.*;
import exceptions.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.sql.*;

public class PainelAtores extends JPanel
{
    private Sistema sistema = new Sistema();

    private final JPanel painelCadastrar = new JPanel();
    private final JPanel painelRemover = new JPanel();
    private final JPanel painelConsultar = new JPanel();
    private JComboBox<Ator> comboAtor = new JComboBox();
    private JComboBox<Ator> comboRemover = new JComboBox();

    public PainelAtores()
    {
        setLayout(null);

        try
        {
            for(Ator ator : sistema.atores())
            {
                comboAtor.addItem(ator);
                comboRemover.addItem(ator);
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
        JLabel infoNascimentoBusca = new JLabel("Nascimento");
        JTextField nascimentoBusca = new JTextField();
        JLabel infoSexoBusca = new JLabel("Sexo");
        JTextField sexoBusca = new JTextField();
        JLabel infoBiografiaBusca = new JLabel("Biografia");
        JTextArea biografiaBusca = new JTextArea();
        JScrollPane scrollBusca = new JScrollPane(biografiaBusca, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        JButton botaoCadastrar = new JButton("Cadastrar");

        infoPesquisaBusca.setBounds(25,25,185,20);
        pesquisaBusca.setBounds(25,45,90,20);
        botaoBusca.setBounds(120,45,90,20);
        infoNomeBusca.setBounds(25,75,185,20);
        nomeBusca.setBounds(25,95,185,20);
        infoNascimentoBusca.setBounds(25,125,90,20);
        nascimentoBusca.setBounds(25,145,90,20);
        infoSexoBusca.setBounds(120,125,90,20);
        sexoBusca.setBounds(120,145,90,20);
        infoBiografiaBusca.setBounds(25,175,185,20);
        scrollBusca.setBounds(25,195,185,65);
        botaoCadastrar.setBounds(25,275,185,25);

        nomeBusca.setEditable(false);
        nascimentoBusca.setEditable(false);
        sexoBusca.setEditable(false);
        biografiaBusca.setEditable(false);
        biografiaBusca.setBorder(null);
        biografiaBusca.setBackground(nomeBusca.getBackground());
        biografiaBusca.setLineWrap(true);
        biografiaBusca.setWrapStyleWord(true);
        scrollBusca.setBorder(nomeBusca.getBorder());
        scrollBusca.setBackground(nomeBusca.getBackground());

        painelCadastrar.add(infoPesquisaBusca);
        painelCadastrar.add(pesquisaBusca);
        painelCadastrar.add(botaoBusca);
        painelCadastrar.add(infoNomeBusca);
        painelCadastrar.add(nomeBusca);
        painelCadastrar.add(infoNascimentoBusca);
        painelCadastrar.add(nascimentoBusca);
        painelCadastrar.add(infoSexoBusca);
        painelCadastrar.add(sexoBusca);
        painelCadastrar.add(infoBiografiaBusca);
        painelCadastrar.add(scrollBusca);
        painelCadastrar.add(botaoCadastrar);

        botaoBusca.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    nomeBusca.setText("");
                    nascimentoBusca.setText("");
                    sexoBusca.setText("");
                    biografiaBusca.setText("");

                    if(pesquisaBusca.getText().length() > 0)
                    {
                        Ator ator = sistema.novoAtor(pesquisaBusca.getText());

                        if(ator != null)
                        {
                            nomeBusca.setText(ator.getNome());
                            nascimentoBusca.setText(ator.getNascimento());
                            sexoBusca.setText(ator.getSexo().getDescricao());
                            biografiaBusca.setText((ator.getBiografia()));
                            biografiaBusca.setCaretPosition(0);
                        }

                        else
                        {
                            JOptionPane.showMessageDialog(null, "Ator não encontrado", "Erro", JOptionPane.ERROR_MESSAGE);
                        }
                    }

                    else
                    {
                        JOptionPane.showMessageDialog(null, "Ator não encontrado", "Erro", JOptionPane.ERROR_MESSAGE);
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
                        Ator ator = sistema.novoAtor(nomeBusca.getText());
                        sistema.insert(ator);
                        comboAtor.addItem(ator);
                        comboRemover.addItem(ator);

                        pesquisaBusca.setText("");
                        nomeBusca.setText("");
                        nascimentoBusca.setText("");
                        sexoBusca.setText("");
                        biografiaBusca.setText("");

                        JOptionPane.showMessageDialog(null, "Ator cadastrado!", "Sucesso", JOptionPane.PLAIN_MESSAGE);
                    }

                    else
                    {
                        JOptionPane.showMessageDialog(null, "Nenhum ator selecionado", "Erro", JOptionPane.ERROR_MESSAGE);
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

        JLabel infoPesquisaConsulta = new JLabel("Atores");
        JLabel infoNomeConsulta = new JLabel("Nome");
        JTextField nomeConsulta = new JTextField();
        JLabel infoNascimentoConsulta = new JLabel("Nascimento");
        JTextField nascimentoConsulta = new JTextField();
        JLabel infoSexoConsulta = new JLabel("Sexo");
        JComboBox<String> sexoConsulta = new JComboBox<String>();
        JLabel infoBiografiaConsulta = new JLabel("Biografia");
        JTextArea biografiaConsulta = new JTextArea();
        JScrollPane scrollConsulta = new JScrollPane(biografiaConsulta, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        JButton botaoAlterar = new JButton("Alterar");

        infoPesquisaConsulta.setBounds(25,25,185,20);
        comboAtor.setBounds(25,45,185,20);
        infoNomeConsulta.setBounds(25,75,185,20);
        nomeConsulta.setBounds(25,95,185,20);
        infoNascimentoConsulta.setBounds(25,125,90,20);
        nascimentoConsulta.setBounds(25,145,90,20);
        infoSexoConsulta.setBounds(120,125,90,20);
        sexoConsulta.setBounds(120,145,90,20);
        infoBiografiaConsulta.setBounds(25,175,185,20);
        scrollConsulta.setBounds(25,195,185,65);
        botaoAlterar.setBounds(25,275,185,25);

        sexoConsulta.addItem("Feminino");
        sexoConsulta.addItem("Masculino");
        sexoConsulta.addItem("Não-binário");

        biografiaConsulta.setBorder(null);
        biografiaConsulta.setBackground(nomeConsulta.getBackground());
        biografiaConsulta.setLineWrap(true);
        biografiaConsulta.setWrapStyleWord(true);
        scrollConsulta.setBackground(nomeConsulta.getBackground());
        scrollConsulta.setBorder(nomeConsulta.getBorder());

        painelConsultar.add(infoPesquisaConsulta);
        painelConsultar.add(comboAtor);
        painelConsultar.add(infoNomeConsulta);
        painelConsultar.add(nomeConsulta);
        painelConsultar.add(infoNascimentoConsulta);
        painelConsultar.add(nascimentoConsulta);
        painelConsultar.add(infoSexoConsulta);
        painelConsultar.add(sexoConsulta);
        painelConsultar.add(infoBiografiaConsulta);
        painelConsultar.add(scrollConsulta);
        painelConsultar.add(botaoAlterar);

        comboAtor.addPopupMenuListener(new PopupMenuListener()
        {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e)
            {

            }

            public void popupMenuWillBecomeInvisible(PopupMenuEvent e)
            {
                if(comboAtor.getItemCount() > 0)
                {
                    Ator atorConsulta = (Ator) comboAtor.getSelectedItem();

                    nomeConsulta.setText(atorConsulta.getNome());
                    nascimentoConsulta.setText(atorConsulta.getNascimento());
                    sexoConsulta.setSelectedItem(atorConsulta.getSexo().getDescricao());
                    biografiaConsulta.setText(atorConsulta.getBiografia());
                    biografiaConsulta.setCaretPosition(0);
                }
            }

            public void popupMenuCanceled(PopupMenuEvent e)
            {

            }
        });

        nascimentoConsulta.addKeyListener(new KeyAdapter()
        {
            public void keyTyped(KeyEvent evt)
            {
                if((nascimentoConsulta.getText().length() == 4 || nascimentoConsulta.getText().length() == 7) && evt.getKeyChar() != '-')
                {
                    evt.consume();
                }

                else if((nascimentoConsulta.getText().length() == 0 || nascimentoConsulta.getText().length() == 1 || nascimentoConsulta.getText().length() == 2 || nascimentoConsulta.getText().length() == 3 || nascimentoConsulta.getText().length() == 5 || nascimentoConsulta.getText().length() == 6 || nascimentoConsulta.getText().length() == 8 || nascimentoConsulta.getText().length() == 9) && !Character.isDigit(evt.getKeyChar()))
                {
                    evt.consume();
                }

                else if(nascimentoConsulta.getText().length() > 9)
                {
                    evt.consume();
                }
            }
        });

        botaoAlterar.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                if(nomeConsulta.getText().length() > 0 && nascimentoConsulta.getText().length() > 0 && sexoConsulta.getSelectedItem() != null && biografiaConsulta.getText().length() > 0)
                {
                    Ator ator = (Ator) comboAtor.getSelectedItem();

                    Sexo sexo;

                    if(sexoConsulta.getSelectedItem().equals("Feminino"))
                    {
                        sexo = Sexo.FEMININO;
                    }

                    else if(sexoConsulta.getSelectedItem().equals("Masculino"))
                    {
                        sexo = Sexo.MASCULINO;
                    }

                    else
                    {
                        sexo = Sexo.NAOBINARIO;
                    }

                    ator.setNome(nomeConsulta.getText());
                    ator.setNascimento(nascimentoConsulta.getText());
                    ator.setSexo(sexo);
                    ator.setBiografia(biografiaConsulta.getText());

                    try
                    {
                        sistema.update(ator);
                        JOptionPane.showMessageDialog(null, "Ator alterado!", "Sucesso", JOptionPane.PLAIN_MESSAGE);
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
                    JOptionPane.showMessageDialog(null, "Nem todos os campos estão preenchidos", "Erro", JOptionPane.ERROR_MESSAGE);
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
                Ator ator = (Ator) comboRemover.getSelectedItem();

                if(ator != null)
                {
                    try
                    {
                        sistema.delete(ator);
                        comboAtor.removeItem(ator);
                        comboRemover.removeItem(ator);
                        JOptionPane.showMessageDialog(null, "Ator removido!", "Sucesso", JOptionPane.PLAIN_MESSAGE);

                        nomeConsulta.setText("");
                        nascimentoConsulta.setText("");
                        sexoConsulta.setSelectedItem("Feminino");
                        biografiaConsulta.setText("");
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
                    JOptionPane.showMessageDialog(null, "Nenhum ator selecionado", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void atualizar()
    {
        comboAtor.removeAllItems();
        comboRemover.removeAllItems();

        try
        {
            for(Ator ator : sistema.atores())
            {
                comboAtor.addItem(ator);
                comboRemover.addItem(ator);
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
