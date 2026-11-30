
package DAO;

import util.Conectar;
import model.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PreparosDAO {
    public void cadastrar(Preparos p) throws ClassNotFoundException, SQLException{
        Connection con = Conectar.getConexao();
        PreparedStatement inserir = con.prepareStatement("insert into Preparos (nome,categoria,descricao,ingredientes,tempo,preco_custo,preco_venda,lucro,complexidade) values (?,?,?,?,?,?,?,?,?)");
        inserir.setString(1, p.getNome());
        inserir.setString(2, p.getCategoria().toString());
        inserir.setString(3, p.getDescricao());
        inserir.setString(4, p.getIngredientes());
        inserir.setString(5, p.getTempoPreparo());
        inserir.setDouble(6, p.getPrecoCusto());
        inserir.setDouble(7, p.getPrecoVenda());
        inserir.setDouble(8, ((p.getPrecoVenda())- (p.getPrecoCusto())));
        inserir.setString(9, p.getComplexidade().toString());
        inserir.execute();
        con.close();
    }
    
    public void deletar(Preparos p) throws ClassNotFoundException, SQLException{
        Connection con = Conectar.getConexao();
        PreparedStatement deletar = con.prepareStatement("delete from Preparos where id=?");
        deletar.setInt(1, p.getId());
        deletar.execute();
        con.close();
    }
    
    public void atualizar(Preparos p) throws ClassNotFoundException, SQLException{
        Connection con = Conectar.getConexao();
        PreparedStatement atualizar = con.prepareStatement("update Preparos set nome=?, categoria=?, descricao=?, ingredientes=?, tempo=?, preco_custo=?, preco_venda=?, lucro=?, complexidade=? where id=?");
        atualizar.setString(1, p.getNome());
        atualizar.setString(2, p.getCategoria().toString());
        atualizar.setString(3, p.getDescricao());
        atualizar.setString(4, p.getIngredientes());
        atualizar.setString(5, p.getTempoPreparo());
        atualizar.setDouble(6, p.getPrecoCusto());
        atualizar.setDouble(7, p.getPrecoVenda());
        atualizar.setDouble(8, (p.getPrecoVenda()- p.getPrecoCusto()));
        atualizar.setString(9, p.getComplexidade().toString());
        atualizar.setInt(10, p.getId());
        atualizar.execute();
        con.close();
    }
    
    public Preparos consultar(Preparos p) throws ClassNotFoundException, SQLException{
        Connection con = Conectar.getConexao();
        PreparedStatement buscar = con.prepareStatement("select * from Preparos where id=?");
        buscar.setInt(1, p.getId());
        ResultSet resultado = buscar.executeQuery();
        Preparos prep = new Preparos();
        if (resultado.next()){
            prep.setId(resultado.getInt("id"));
            prep.setNome(resultado.getString("nome"));
            prep.setCategoria(Categoria.valueOf(resultado.getString("categoria")));
            prep.setDescricao(resultado.getString("descricao"));
            prep.setIngredientes(resultado.getString("ingredientes"));
            prep.setTempoPreparo(resultado.getString("tempo"));
            prep.setPrecoCusto(resultado.getDouble("preco_custo"));
            prep.setPrecoVenda(resultado.getDouble("preco_venda"));
            prep.setLucro(resultado.getDouble("lucro"));
            prep.setComplexidade(Complexidade.valueOf(resultado.getString("complexidade")));
        }
        return prep;
    }
    
    public List<Preparos> consultartodos() throws ClassNotFoundException, SQLException{
        Connection con = Conectar.getConexao();
        PreparedStatement listagem = con.prepareStatement("select * from Preparos");
        ResultSet resultado = listagem.executeQuery();
        List <Preparos> cardapio = new ArrayList<>();
        while (resultado.next()){
            Preparos prep = new Preparos();
            prep.setId(resultado.getInt("id"));
            prep.setNome(resultado.getString("nome"));
            prep.setCategoria(Categoria.valueOf(resultado.getString("categoria")));
            prep.setDescricao(resultado.getString("descricao"));
            prep.setIngredientes(resultado.getString("ingredientes"));
            prep.setTempoPreparo(resultado.getString("tempo"));
            prep.setPrecoCusto(resultado.getDouble("preco_custo"));
            prep.setPrecoVenda(resultado.getDouble("preco_venda"));
            prep.setLucro(resultado.getDouble("lucro"));
            prep.setComplexidade(Complexidade.valueOf(resultado.getString("complexidade")));
            cardapio.add(prep);
        }
        return cardapio;
    }
    
    public List<Preparos> filtrar(Categoria c) throws ClassNotFoundException, SQLException{
        Connection con = Conectar.getConexao();
        PreparedStatement filtro = con.prepareStatement("select * from Preparos where categoria = ?");
        filtro.setString(1, c.toString());
        ResultSet resultado = filtro.executeQuery();
        List <Preparos> cardapio = new ArrayList<>();
        while (resultado.next()){
            Preparos prep = new Preparos();
            prep.setId(resultado.getInt("id"));
            prep.setNome(resultado.getString("nome"));
            prep.setCategoria(Categoria.valueOf(resultado.getString("categoria")));
            prep.setDescricao(resultado.getString("descricao"));
            prep.setIngredientes(resultado.getString("ingredientes"));
            prep.setTempoPreparo(resultado.getString("tempo"));
            prep.setPrecoCusto(resultado.getDouble("preco_custo"));
            prep.setPrecoVenda(resultado.getDouble("preco_venda"));
            prep.setLucro(resultado.getDouble("lucro"));
            prep.setComplexidade(Complexidade.valueOf(resultado.getString("complexidade")));
            cardapio.add(prep);
        }
        return cardapio;
    }
}
