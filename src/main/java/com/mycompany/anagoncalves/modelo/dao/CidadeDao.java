/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anagoncalves.modelo.dao;

import com.mycompany.anagoncalves.modelo.entidade.Cidade;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CidadeDao extends GenericoDAO<Cidade> {

    public void salvar(Cidade objCidade){
        String sql = "INSERT INTO CIDADE(nomeCidade, ufCidade) VALUES(?, ?)";
        save(sql, objCidade.getNomeCidade(), objCidade.getUfCidade());
    }
    
    public void alterar(Cidade objCidade){
        String sql = "UPDATE CIDADE SET nomeCidade=?, ufCidade=? WHERE codigoCidade=?";
        save(sql, objCidade.getNomeCidade(), objCidade.getUfCidade(), objCidade.getCodigoCidade());
    }
    
    public void excluir(Cidade objCidade){
        String sql = "DELETE FROM CIDADE WHERE codigoCidade=?";
        save(sql, objCidade.getCodigoCidade());
    }
    
    public List<Cidade> buscarTodasCidades(){
        String sql = "SELECT * FROM CIDADE";
        return buscarTodos(sql, new CidadeRowMapper());
    }
    
    public Cidade buscarCidadePorId(int id){
        String sql = "SELECT * FROM CIDADE WHERE codigoCidade=?";
        return buscarPorId(sql, new CidadeRowMapper(), id);
    }
    
    private static class CidadeRowMapper implements RowMapper<Cidade>{
        
        @Override
        public Cidade mapRow(ResultSet rs) throws SQLException {
            Cidade objCidade = new Cidade();
            objCidade.setCodigoCidade(rs.getInt("codigoCidade"));
            objCidade.setNomeCidade(rs.getString("nomeCidade"));
            objCidade.setUfCidade(rs.getString("ufCidade"));
            
            System.out.println("Mapeando o objeto: " + objCidade.toString());
            return objCidade;
        }
    }
}