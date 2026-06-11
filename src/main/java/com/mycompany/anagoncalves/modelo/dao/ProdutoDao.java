/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anagoncalves.modelo.dao;

import com.mycompany.anagoncalves.modelo.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProdutoDao extends GenericoDAO<Produto> {

    public void salvar(Produto objProduto) {
        String sql = "INSERT INTO PRODUTO(nomeProduto, valorCompra, valorVenda, quantidadeEstoque) VALUES(?, ?, ?, ?)";
        save(sql, objProduto.getNomeProduto(), objProduto.getValorCompra(), objProduto.getValorVenda(), objProduto.getQuantidadeEstoque());
    }

    public void alterar(Produto objProduto) {
        String sql = "UPDATE PRODUTO SET nomeProduto=?, valorCompra=?, valorVenda=?, quantidadeEstoque=? WHERE codigo=?";
        save(sql, objProduto.getNomeProduto(), objProduto.getValorCompra(), objProduto.getValorVenda(), objProduto.getQuantidadeEstoque(), objProduto.getCodigo());
    }

    public void excluir(Produto objProduto) {
        String sql = "DELETE FROM PRODUTO WHERE codigo=?";
        save(sql, objProduto.getCodigo());
    }

    public List<Produto> buscarTodosProdutos() {
        String sql = "SELECT * FROM PRODUTO";
        return buscarTodos(sql, new ProdutoRowMapper());
    }

    public Produto buscarProdutoPorId(int id) {
        String sql = "SELECT * FROM PRODUTO WHERE codigo=?";
        return buscarPorId(sql, new ProdutoRowMapper(), id);
    }

    private static class ProdutoRowMapper implements RowMapper<Produto> {

        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
            Produto objProduto = new Produto();
            objProduto.setCodigo(rs.getInt("codigo"));
            objProduto.setNomeProduto(rs.getString("nomeProduto"));
            objProduto.setValorCompra(rs.getDouble("valorCompra"));
            objProduto.setValorVenda(rs.getDouble("valorVenda"));
            objProduto.setQuantidadeEstoque(rs.getInt("quantidadeEstoque"));

            System.out.println("Mapeando o objeto: " + objProduto.toString());
            return objProduto;
        }
    }
}
