package persistence;

import java.sql.*;
import java.util.*;

import data.*;
import exceptions.*;

public class AtorDAO
{
    private static AtorDAO instance = null;

    private PreparedStatement delete;
    private PreparedStatement insert;
    private PreparedStatement select;
    private PreparedStatement slctal;
    private PreparedStatement slctid;
    private PreparedStatement update;

    private AtorDAO() throws ClassNotFoundException, SelectException, SQLException
    {
        Connection connection = Connect.conectar();

        delete = connection.prepareStatement("delete from atores where identificador = ?");
        insert = connection.prepareStatement("insert into atores(identificador, etiqueta, nome, biografia, nascimento, sexo) values(?, ?, ?, ?, ?, ?)");
        select = connection.prepareStatement("select * from atores where identificador = ?");
        slctal = connection.prepareStatement("select * from atores");
        slctid = connection.prepareStatement("select nextval('identificadores_atores')");
        update = connection.prepareStatement("update atores set etiqueta = ?, nome = ?, biografia = ?, nascimento = ?, sexo = ? where identificador = ?");
    }

    public static AtorDAO instanciar() throws ClassNotFoundException, SelectException, SQLException
    {
        if(instance == null)
        {
            instance = new AtorDAO();
        }

        return instance;
    }

    public void delete(Ator ator) throws DeleteException, SQLException, SelectException, ClassNotFoundException
    {
        ElencoDAO.instanciar().dltact(ator);

        try
        {
            delete.setInt(1, ator.getIdentificador());
            delete.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new DeleteException("Erro ao deletar ator do banco de dados.");
        }
    }

    public void insert(Ator ator) throws InsertException, SelectException
    {
        try
        {
            ator.setIdentificador(slctid());

            insert.setInt(1, ator.getIdentificador());
            insert.setString(2, ator.getEtiqueta());
            insert.setString(3, ator.getNome());
            insert.setString(4, ator.getBiografia());
            insert.setString(5, ator.getNascimento());
            insert.setInt(6, ator.getSexo().ordinal() + 1);

            insert.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new InsertException("Erro ao inserir ator no banco de dados.");
        }
    }

    public Ator select(int identificador) throws SelectException
    {
        try
        {
            select.setInt(1, identificador);
            ResultSet rs = select.executeQuery();

            if(rs.next())
            {
                String etiqueta = rs.getString(2);
                String nome = rs.getString(3);
                String biografia =  rs.getString(4);
                String nascimento = rs.getString(5);
                Sexo sexo;

                if(rs.getInt(6) == 1) sexo = Sexo.FEMININO;
                else if(rs.getInt(6) == 2) sexo = Sexo.MASCULINO;
                else sexo = Sexo.NAOBINARIO;

                return new Ator(identificador, etiqueta, nome, biografia, nascimento, sexo);
            }
        }

        catch(SQLException exception)
        {
            throw new SelectException("Erro ao selecionar ator no banco de dados.");
        }

        return null;
    }

    public List<Ator> slctal() throws SelectException
    {
        List<Ator> atores = new LinkedList<Ator>();

        try
        {
            ResultSet rs = slctal.executeQuery();

            while(rs.next())
            {
                int identificador = rs.getInt(1);
                String etiqueta = rs.getString(2);
                String nome = rs.getString(3);
                String biografia =  rs.getString(4);
                String nascimento = rs.getString(5);
                Sexo sexo;

                if(rs.getInt(6) == 1) sexo = Sexo.FEMININO;
                else if(rs.getInt(6) == 2) sexo = Sexo.MASCULINO;
                else sexo = Sexo.NAOBINARIO;

                atores.add(new Ator(identificador, etiqueta, nome, biografia, nascimento, sexo));
            }
        }

        catch(SQLException exception)
        {
            throw new SelectException("Erro ao buscar atores no banco de dados.");
        }

        return atores;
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
            throw new SelectException("Erro ao selecionar novo identificador para ator no banco de dados.");
        }

        return 0;
    }

    public void update(Ator ator) throws UpdateException
    {
        try
        {
            update.setString(1, ator.getEtiqueta());
            update.setString(2, ator.getNome());
            update.setString(3, ator.getBiografia());
            update.setString(4, ator.getNascimento());
            update.setInt(5, ator.getSexo().ordinal() + 1);
            update.setInt(6, ator.getIdentificador());

            update.executeUpdate();
        }

        catch(SQLException exception)
        {
            throw new UpdateException("Erro ao atualizar ator no banco de dados.");
        }
    }
}
