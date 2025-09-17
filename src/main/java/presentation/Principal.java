package presentation;

import java.sql.*;
import java.util.*;
import javax.swing.*;

import data.*;
import exceptions.*;
import persistence.*;
import business.*;

public class Principal extends JFrame
{
    public Principal()
    {
        int altura = 610;
        int largura = 615;

        setTitle("IMDb");
        setBounds((1920 - largura) / 2,(1080 - altura) / 2, largura, altura);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args)
    {
        Principal janela = new Principal();
        janela.add(new Abas());
        janela.setVisible(true);
    }
}
