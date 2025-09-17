package persistence;

import java.sql.*;
import java.util.*;

import data.*;
import exceptions.*;

public class FilmeDAO
{
    private static FilmeDAO instance = null;

    private PreparedStatement delete;
    private PreparedStatement insert;
    private PreparedStatement select;
    private PreparedStatement slctal;
    private PreparedStatement slctid;
    private PreparedStatement update;

    private FilmeDAO() throws ClassNotFoundException, SelectException, SQLException
    {
        Connection connection = Connect.conectar();

        delete = connection.prepareStatement("delete from filmes where identificador = ?");
        insert = connection.prepareStatement("insert into filmes(identificador, etiqueta, nome, ano, ranque) values(?, ?, ?, ?, ?)");
        select = connection.prepareStatement("select * from filmes where identificador = ?");
        slctal = connection.prepareStatement("select * from filmes");
        slctid = connection.prepareStatement("select nextval('identificadores_filmes')");
        update = connection.prepareStatement("update filmes set etiqueta = ?, nome = ?, ano = ?, ranque = ? where identificador = ?");
    }

    public static FilmeDAO instanciar() throws ClassNotFoundException, SelectException, SQLException
    {
        if(instance == null)
        {
            instance = new FilmeDAO();
        }

        return instance;
    }

    public void delete(Filme filme) throws DeleteException, SQLException, SelectException, ClassNotFoundException
    {
        ElencoDAO.instanciar().dltmve(filme);

        try
        {
            delete.setInt(1, filme.getIdentificador());
            delete.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new DeleteException("Erro ao deletar filme do banco de dados.");
        }
    }

    public void insert(Filme filme) throws InsertException, SelectException, ClassNotFoundException
    {
        try
        {
            filme.setIdentificador(slctid());

            insert.setInt(1, filme.getIdentificador());
            insert.setString(2, filme.getEtiqueta());
            insert.setString(3, filme.getNome());
            insert.setInt(4, filme.getAno());
            insert.setInt(5, filme.getRanque());
            insert.executeUpdate();

            for(Ator ator : filme.getElenco())
            {
                ElencoDAO.instanciar().insert(filme, ator);
            }
        }

        catch(SQLException exception)
        {
            throw new InsertException("Erro ao inserir filme no banco de dados.");
        }
    }

    public Filme select(int identificador) throws SelectException, ClassNotFoundException
    {
        try
        {
            select.setInt(1, identificador);
            ResultSet rs = select.executeQuery();

            if(rs.next())
            {
                String etiqueta = rs.getString(2);
                String nome = rs.getString(3);
                int ano =  rs.getInt(4);
                int ranque = rs.getInt(5);

                Filme filme = new Filme(identificador, etiqueta, nome, ano, ranque);

                for(Ator ator : ElencoDAO.instanciar().select(filme))
                {
                    filme.getElenco().add(ator);
                }
            }
        }

        catch(SQLException exception)
        {
            throw new SelectException("Erro ao selecionar filme no banco de dados.");
        }

        return null;
    }

    public List<Filme> slctal() throws SelectException, ClassNotFoundException
    {
        List<Filme> filmes = new LinkedList<Filme>();

        try
        {
            ResultSet rs = slctal.executeQuery();

            while(rs.next())
            {
                int identificador = rs.getInt(1);
                String etiqueta = rs.getString(2);
                String nome = rs.getString(3);
                int ano =  rs.getInt(4);
                int ranque = rs.getInt(5);

                Filme filme = new Filme(identificador, etiqueta, nome, ano, ranque);

                for(Ator ator : ElencoDAO.instanciar().select(filme))
                {
                    filme.getElenco().add(ator);
                }

                filmes.add(filme);
            }
        }

        catch(SQLException exception)
        {
            throw new SelectException("Erro ao buscar filmes no banco de dados.");
        }

        return filmes;
    }

    public int slctid() throws SelectException
    {
        try
        {
            ResultSet rs = slctid.executeQuery();

            if(rs.next())
            {
                return rs.getInt(1);
            }
        }

        catch(SQLException exception)
        {
            throw new SelectException("Erro ao selecionar novo identificador para filme no banco de dados.");
        }

        return 0;
    }

    public void update(Filme filme) throws UpdateException
    {
        try
        {
            update.setString(1, filme.getEtiqueta());
            update.setString(2, filme.getNome());
            update.setInt(3, filme.getAno());
            update.setInt(4, filme.getRanque());
            update.setInt(5, filme.getIdentificador());
            update.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new UpdateException("Erro ao atualizar filme no banco de dados.");
        }
    }
}