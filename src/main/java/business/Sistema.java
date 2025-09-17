package business;

import com.google.gson.*;

import java.sql.*;
import java.util.*;
import kong.unirest.*;

import exceptions.*;
import persistence.*;
import data.*;

public class Sistema
{
    /* Comunicação com a interface de programação de aplicação */

    public Ator novoAtor(String nome) throws ClassNotFoundException, SelectException, SQLException
    {
        String etiqueta = buscarEtiqueta(nome);

        HttpResponse<String> resposta = Unirest.get("https://online-movie-database.p.rapidapi.com/actors/get-bio?nconst=" + etiqueta)
                .header("X-RapidAPI-Host", "online-movie-database.p.rapidapi.com")
                .header("X-RapidAPI-Key", "a58d8049eamsh8f882133212b7dap1ae3c7jsna6b39cd8dc68")
                .asString();

        JsonParser conversor = new JsonParser();

        if(resposta.getBody().toString() == "")
        {
            return null;
        }

        JsonObject objeto = conversor.parse(resposta.getBody().toString()).getAsJsonObject();
        JsonObject biografia = (JsonObject) objeto.get("miniBios").getAsJsonArray().get(0);
        String texto = biografia.get("text").getAsString();
        texto = texto.replace("\n", "").replace("\r", "");

        if(texto.length() > 500)
        {
            texto = texto.substring(0, 490) + "[...]";
        }

        Ator ator = new Ator();
        ator.setEtiqueta(objeto.get("id").getAsString());
        ator.setNome(objeto.get("name").getAsString());
        ator.setNascimento(objeto.get("birthDate").getAsString());
        ator.setBiografia(texto);

        String sexo = objeto.get("gender").getAsString();

        switch(sexo)
        {
            case "female":
                ator.setSexo(Sexo.FEMININO);
                break;

            case "male":
                ator.setSexo(Sexo.MASCULINO);
                break;

            default:
                ator.setSexo(Sexo.NAOBINARIO);
                break;
        }

        return ator;
    }

    public Filme novoFilme(String pesquisa) throws ClassNotFoundException, SelectException, SQLException, InsertException, RegisteredException
    {
        HttpResponse<String> resposta = Unirest.get("https://online-movie-database.p.rapidapi.com/auto-complete?q=" + pesquisa)
                .header("X-RapidAPI-Host", "online-movie-database.p.rapidapi.com")
                .header("X-RapidAPI-Key", "a58d8049eamsh8f882133212b7dap1ae3c7jsna6b39cd8dc68")
                .asString();

        JsonParser conversor = new JsonParser();
        JsonObject resultado = conversor.parse(resposta.getBody().toString()).getAsJsonObject();
        JsonArray arranjo = resultado.get("d").getAsJsonArray();
        JsonObject objeto = arranjo.get(0).getAsJsonObject();

        if(objeto.get("y") == null)
        {
            return null;
        }

        Filme filme = new Filme();
        filme.setNome(objeto.get("l").getAsString());
        filme.setEtiqueta(objeto.get("id").getAsString());
        filme.setAno(objeto.get("y").getAsInt());
        filme.setRanque(objeto.get("rank").getAsInt());

        List<String> elenco = new ArrayList<String>(Arrays.asList(objeto.get("s").getAsString().split(", ")));

        for(String nome : elenco)
        {
            Ator ator = buscarAtor(nome);

            if(ator != null)
            {
                filme.adicionarAtor(ator);
            }

            else
            {

                filme.adicionarAtor(novoAtor(nome));
            }
        }

        return filme;
    }

    public String buscarEtiqueta(String pesquisa)
    {
        HttpResponse<String> resposta = Unirest.get("https://online-movie-database.p.rapidapi.com/auto-complete?q=" + pesquisa)
                .header("X-RapidAPI-Host", "online-movie-database.p.rapidapi.com")
                .header("X-RapidAPI-Key", "a58d8049eamsh8f882133212b7dap1ae3c7jsna6b39cd8dc68")
                .asString();

        JsonParser conversor = new JsonParser();
        JsonObject resultado = conversor.parse(resposta.getBody().toString()).getAsJsonObject();
        JsonArray arranjo = resultado.get("d").getAsJsonArray();
        JsonObject objeto = (JsonObject) arranjo.get(0);

        if(objeto.get("id").getAsString().charAt(0) != 'n')
        {
            objeto = (JsonObject) arranjo.get(1);
        }

        String etiqueta = objeto.get("id").getAsString();

        return etiqueta;
    }

    /* Comunicação com o banco de dados */

    public void delete(Ator ator) throws ClassNotFoundException, DeleteException, SelectException, SQLException
    {
        AtorDAO.instanciar().delete(ator);
    }

    public void delete(Filme filme) throws ClassNotFoundException, DeleteException, SelectException, SQLException
    {
        FilmeDAO.instanciar().delete(filme);
    }

    public void insert(Ator ator) throws ClassNotFoundException, InsertException, SelectException, SQLException, RegisteredException
    {
        if(ator != null && !cadastrado(ator))
        {
            AtorDAO.instanciar().insert(ator);
        }

        else
        {
            throw new RegisteredException("Ator cadastrado previamente");
        }
    }

    public void insert(Filme filme) throws ClassNotFoundException, InsertException, SelectException, SQLException
    {
        if(filme != null && !cadastrado(filme))
        {
            for(Ator ator : filme.getElenco())
            {
                if(ator != null && !cadastrado(ator))
                {
                    AtorDAO.instanciar().insert(ator);
                }
            }

            FilmeDAO.instanciar().insert(filme);
        }
    }

    public void selectAtor(int identificador) throws SQLException, SelectException, ClassNotFoundException
    {
        AtorDAO.instanciar().select(identificador);
    }

    public void selectFilme(int identificador) throws SQLException, SelectException, ClassNotFoundException
    {
        FilmeDAO.instanciar().select(identificador);
    }

    public List<Ator> atores() throws ClassNotFoundException, SelectException, SQLException
    {
        return AtorDAO.instanciar().slctal();
    }

    public List<Filme> filmes() throws ClassNotFoundException, SelectException, SQLException
    {
        return FilmeDAO.instanciar().slctal();
    }

    public void update(Ator ator) throws ClassNotFoundException, UpdateException, SelectException, SQLException
    {
        if(ator != null)
        {
            AtorDAO.instanciar().update(ator);
        }
    }

    public void update(Filme filme) throws ClassNotFoundException, UpdateException, SelectException, SQLException
    {
        if(filme != null)
        {
            FilmeDAO.instanciar().update(filme);
        }
    }

    public boolean cadastrado(Ator ator) throws SQLException, SelectException, ClassNotFoundException
    {
        for(Ator cadastrado : atores())
        {
            if(ator.getEtiqueta().equals(cadastrado.getEtiqueta()))
            {
                return true;
            }
        }

        return false;
    }

    public boolean cadastrado(Filme filme) throws SQLException, SelectException, ClassNotFoundException
    {
        for(Filme cadastrado : filmes())
        {
            if(filme.getEtiqueta().equals(cadastrado.getEtiqueta()))
            {
                return true;
            }
        }

        return false;
    }

    /* Comunicação com o utilizador */

    public Ator buscarAtor(String nome) throws ClassNotFoundException, SelectException, SQLException
    {
        for(Ator ator : atores())
        {
            if(nome.equals(ator.getNome()))
            {
                return ator;
            }
        }

        return null;
    }

    public Filme buscarFilme(String nome) throws ClassNotFoundException, SelectException, SQLException
    {
        for(Filme filme : filmes())
        {
            if(nome.equals(filme.getNome()))
            {
                return filme;
            }
        }

        return null;
    }

    public void cadastrarAtor(String nome) throws ClassNotFoundException, InsertException, SelectException, SQLException, RegisteredException
    {
        insert(novoAtor(nome));
    }

    public void cadastrarFilme(String nome) throws ClassNotFoundException, InsertException, SelectException, SQLException, RegisteredException
    {
        insert(novoFilme(nome));
    }
}