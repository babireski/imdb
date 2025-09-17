package data;

public enum Sexo
{
    FEMININO("Feminino"),
    MASCULINO("Masculino"),
    NAOBINARIO("Não-binário");

    private String descricao;

    Sexo(String descricao)
    {
        this.descricao = descricao;
    }

    public String getDescricao()
    {
        return descricao;
    }
}
