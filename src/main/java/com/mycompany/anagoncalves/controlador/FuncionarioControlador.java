/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anagoncalves.controlador;

import com.mycompany.anagoncalves.modelo.dao.CidadeDao;
import com.mycompany.anagoncalves.modelo.dao.FuncionarioDao;
import com.mycompany.anagoncalves.modelo.entidade.Cidade;
import com.mycompany.anagoncalves.modelo.entidade.Funcionario;
import com.mycompany.anagoncalves.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;



@WebServlet(WebConstante.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {
    private Funcionario objFuncionario = new Funcionario();
    private FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    Cidade cidade = new Cidade();
    CidadeDao cidadeDao = new CidadeDao();
    String codigo = "", nomeFuncionario = "", valorCompra = "", valorVenda = "", quantidadeEstoque = "", opcao = "";
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codigo = request.getParameter("codigoFuncionario");
            nomeFuncionario = request.getParameter("nomeFuncionario");
            
            

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }

        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros ausentes. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setNome(nomeFuncionario);
        objFuncionario.setSalario(Double.valueOf(salarioFuncionario));
        objFuncionario.setNascimento(LocalDate.parse(nascimentoFuncionario));
        objFuncionario.getCidade().setCodigoCidade(Integer.valueOf(cidadeFuncionario));

        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem", "Funcionario cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodos();
        request.setAttribute("listaFuncionario", listaFuncionario);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigo", codigo);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("valorCompra", valorCompra);
        request.setAttribute("valorVenda", valorVenda);
        request.setAttribute("quantidadeEstoque", quantidadeEstoque);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodigo(Integer.valueOf(codigo));
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setValorCompra(Double.parseDouble(valorCompra));
        objFuncionario.setValorVenda(Double.parseDouble(valorVenda));
        objFuncionario.setQuantidadeEstoque(Integer.parseInt(quantidadeEstoque));
        objFuncionarioDao.alterar(objFuncionario);
        request.setAttribute("mensagem", "Funcionario alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigo", codigo);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("valorCompra", valorCompra);
        request.setAttribute("valorVenda", valorVenda);
        request.setAttribute("quantidadeEstoque", quantidadeEstoque);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodigo(Integer.valueOf(codigo));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigo", 0);
        request.setAttribute("nomeFuncionario", "");
        request.setAttribute("valorCompra", "");
        request.setAttribute("valorVenda", "");
        request.setAttribute("quantidadeEstoque", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}