package persistence;

import java.sql.*;
import java.util.*;

import data.*;
import exceptions.*;

public class ElencoDAO
{
    private static ElencoDAO instance = null;
    private static AtorDAO atorDAO = null;

    private PreparedStatement dltact;
    private PreparedStatement dltmve;
    private PreparedStatement insert;
    private PreparedStatement select;
    private PreparedStatement slctid;

    private ElencoDAO() throws ClassNotFoundException, SelectException, SQLException
    {
        Connection connection = Connect.conectar();

        dltact = connection.prepareStatement("delete from elenco where ator = ?");
        dltmve = connection.prepareStatement("delete from elenco where filme = ?");
        insert = connection.prepareStatement("insert into elenco(identificador, filme, ator) values(?, ?, ?)");
        select = connection.prepareStatement("select * from elenco where filme = ?");
        slctid = connection.prepareStatement("select nextval('identificadores_elenco')");

        atorDAO = AtorDAO.instanciar();
    }

    public static ElencoDAO instanciar() throws ClassNotFoundException, SelectException, SQLException
    {
        if(instance == null)
        {
            instance = new ElencoDAO();
        }

        return instance;
    }

    public void dltact(Ator ator) throws DeleteException
    {
        try
        {
            dltact.setInt(1, ator.getIdentificador());
            dltact.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new DeleteException("Erro ao deletar relação ator-filme do banco de dados.");
        }
    }

    public void dltmve(Filme filme) throws DeleteException
    {
        try
        {
            dltmve.setInt(1, filme.getIdentificador());
            dltmve.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new DeleteException("Erro ao deletar relação ator-filme do banco de dados.");
        }
    }

    public void insert(Filme filme, Ator ator) throws InsertException, SelectException
    {
        try
        {
            insert.setInt(1, slctid());
            insert.setInt(2, filme.getIdentificador());
            insert.setInt(3, ator.getIdentificador());
            insert.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new InsertException("Erro ao inserir relação ator-filme no banco de dados.");
        }
    }

    public List<Ator> select(Filme filme) throws SelectException
    {
        List<Ator> elenco = new LinkedList<Ator>();

        try
        {
            select.setInt(1, filme.getIdentificador());
            ResultSet rs = select.executeQuery();

            while(rs.next())
            {
                elenco.add(atorDAO.select(rs.getInt(3)));
            }
        }

        catch(SQLException exception)
        {
            throw new SelectException("Erro ao selecionar elenco no banco de dados.");
        }

        return elenco;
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
            throw new SelectException("Erro ao selecionar novo identificador para relação ator-filme no banco de dados.");
        }

        return 0;
    }
}
