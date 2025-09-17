package data;

public class Ator
{
    private int identificador;
    private String etiqueta;
    private String nome;
    private String biografia;
    private String nascimento;
    private Sexo sexo;

    /* Construtores */

    public Ator()
    {
        identificador = -1;
    }

    public Ator(int identificador, String etiqueta, String nome, String biografia, String nascimento, Sexo sexo)
    {
        this.identificador = identificador;
        this.etiqueta = etiqueta;
        this.nome = nome;
        this.biografia = biografia;
        this.nascimento = nascimento;
        this.sexo = sexo;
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

    public void setBiografia(String biografia)
    {
        this.biografia = biografia;
    }

    public void setNascimento(String nascimento)
    {
        this.nascimento = nascimento;
    }

    public void setSexo(Sexo sexo)
    {
        this.sexo = sexo;
    }

    /* Getters */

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

    public String getBiografia()
    {
        return biografia;
    }

    public String getNascimento()
    {
        return nascimento;
    }

    public Sexo getSexo()
    {
        return sexo;
    }

    /* Outros */

    public String toString()
    {
        return nome;
    }
}
