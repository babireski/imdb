package data;

import java.util.*;

public class Filme
{
    private List<Ator> elenco = new LinkedList<Ator>();

    private int identificador;
    private String etiqueta;
    private String nome;
    private int ano;
    private int ranque;

    /* Construtores */

    public Filme()
    {
        identificador = -1;
    }

    public Filme(int identificador, String etiqueta, String nome, int ano, int ranque)
    {
        this.identificador = identificador;
        this.etiqueta = etiqueta;
        this.nome = nome;
        this.ano = ano;
        this.ranque = ranque;
    }

    /* Setters */

    public void setIdentificador(int identificador)
    {
        this.identificador = identificador;
    }

    public void setEtiqueta(String etiqueta)
    {
        this.etiqueta = etiqueta;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public void setAno(int ano)
    {
        this.ano = ano;
    }

    public void setRanque(int ranque)
    {
        this.ranque = ranque;
    }

    // Getters

    public int getIdentificador()
    {
        return identificador;
    }

    public String getEtiqueta()
    {
        return etiqueta;
    }

    public String getNome()
    {
        return nome;
    }

    public int getAno()
    {
        return ano;
    }

    public int getRanque()
    {
        return ranque;
    }

    public List<Ator> getElenco()
    {
        return elenco;
    }

    /* Outros */

    public void adicionarAtor(Ator ator)
    {
        elenco.add(ator);
    }

    public String elencoToString()
    {
        String string = "";

        for(Ator ator : elenco)
        {
            if(string.length() > 0)
            {
                string = string + "\n";
            }

            string = string + ator;
        }

        return string;
    }

    public String toString()
    {
        return nome;
    }
}
