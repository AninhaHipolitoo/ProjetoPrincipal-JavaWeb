/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anagoncalves.controlador;

import com.mycompany.anagoncalves.modelo.dao.ProdutoDao;
import com.mycompany.anagoncalves.modelo.entidade.Produto;
import com.mycompany.anagoncalves.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ProdutoControlador")
public class ProdutoControlador extends HttpServlet {

    String codigo = "", nomeProduto = "", valorCompra = "", valorVenda = "", quantidadeEstoque = "", opcao = "";
    Produto objProduto = new Produto();
    ProdutoDao objProdutoDao = new ProdutoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codigo = request.getParameter("codigo");
            nomeProduto = request.getParameter("nomeProduto");
            valorCompra = request.getParameter("valorCompra");
            valorVenda = request.getParameter("valorVenda");
            quantidadeEstoque = request.getParameter("quantidadeEstoque");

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
        objProduto.setNomeProduto(nomeProduto);
        objProduto.setValorCompra(Double.parseDouble(valorCompra));
        objProduto.setValorVenda(Double.parseDouble(valorVenda));
        objProduto.setQuantidadeEstoque(Integer.parseInt(quantidadeEstoque));
        objProdutoDao.salvar(objProduto);
        request.setAttribute("mensagem", "Produto cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroProduto.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigo", codigo);
        request.setAttribute("nomeProduto", nomeProduto);
        request.setAttribute("valorCompra", valorCompra);
        request.setAttribute("valorVenda", valorVenda);
        request.setAttribute("quantidadeEstoque", quantidadeEstoque);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProduto.setCodigo(Integer.valueOf(codigo));
        objProduto.setNomeProduto(nomeProduto);
        objProduto.setValorCompra(Double.parseDouble(valorCompra));
        objProduto.setValorVenda(Double.parseDouble(valorVenda));
        objProduto.setQuantidadeEstoque(Integer.parseInt(quantidadeEstoque));
        objProdutoDao.alterar(objProduto);
        request.setAttribute("mensagem", "Produto alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigo", codigo);
        request.setAttribute("nomeProduto", nomeProduto);
        request.setAttribute("valorCompra", valorCompra);
        request.setAttribute("valorVenda", valorVenda);
        request.setAttribute("quantidadeEstoque", quantidadeEstoque);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProduto.setCodigo(Integer.valueOf(codigo));
        objProdutoDao.excluir(objProduto);
        request.setAttribute("mensagem", "Produto excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigo", 0);
        request.setAttribute("nomeProduto", "");
        request.setAttribute("valorCompra", "");
        request.setAttribute("valorVenda", "");
        request.setAttribute("quantidadeEstoque", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}