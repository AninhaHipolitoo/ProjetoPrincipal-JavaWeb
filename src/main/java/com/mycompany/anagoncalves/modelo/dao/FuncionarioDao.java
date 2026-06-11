/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anagoncalves.modelo.dao;

import com.mycompany.anagoncalves.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario){
        String sql = "INSERT INTO Funcionario(nomeFuncionario, ufFuncionario) VALUES(?, ?,?,?)";
        save(sql, objFuncionario.getNome(), objFuncionario.getSalario(),
        objFuncionario.getNascimento(), objFuncionario.getCidade().getCodigoCidade());
    }
    
    public void alterar(Funcionario objFuncionario){
        String sql = "UPDATE Funcionario SET nomeFuncionario=?, ufFuncionario=? WHERE codigoFuncionario=?";
        save(sql, objFuncionario.getNome(), objFuncionario.getSalario(), objFuncionario.getNascimento());
    }
    
    public void excluir(Funcionario objFuncionario){
        String sql = "DELETE FROM FUNCIONARIO WHERE CODIGOFUNCIONARIO=?";
        save(sql, objFuncionario.getCodigo());
    }
    
    public List<Funcionario> buscarTodasFuncionarios(){
        String sql = "SELECT * FROM FUNCIONARIO";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }
    
    public Funcionario buscarFuncionarioPorId(int id){
        String sql = "SELECT * FROM FUNCIONARIO WHERE CODIGOFUNCIONARIO=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }
    
    private static class FuncionarioRowMapper implements RowMapper<Funcionario>{
        CidadeDao cidadeDao = new CidadeDao();
        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();
            objFuncionario.setCodigo(rs.getInt("CODIGOCIDADE"));
            objFuncionario.setNome(rs.getString("NOME"));
            objFuncionario.setSalario(rs.getDouble("SALARIO"));
            objFuncionario.setNascimento(rs.getDate("NASCIMENTO").toLocalDate());
            
            objFuncionario.setCidade(cidadeDao.buscarCidadePorId(rs.getInt("CODIGOCIDADE"))); //RELAÇÃO OBJETO FUNCIONARIO
           
            System.out.println("Mapeando o objeto: " + objFuncionario.toString());
            return objFuncionario;
        }
    }
}