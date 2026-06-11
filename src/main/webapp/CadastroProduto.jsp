<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%-- Biblioteca jstl --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Produtos</title>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Produto</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigo" value="${codigo}"/>
            <p><label>Nome do Produto:</label> <input type="text" name="nomeProduto" value="${nomeProduto}" size="40"/></p>
            <p><label>Valor de Compra:</label> <input type="text" name="valorCompra" value="${valorCompra}" size="10"/></p>
            <p><label>Valor de Venda:</label> <input type="text" name="valorVenda" value="${valorVenda}" size="10"/></p>
            <p><label>Quantidade em Estoque:</label> <input type="text" name="quantidadeEstoque" value="${quantidadeEstoque}" size="10"/></p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px"/>

        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>

        <h2>${mensagem}</h2>
        <c:if test="${not empty listaProduto}"> <%-- Mostrar o cabeçalho --%>
            <table border="1">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME DO PRODUTO</th>
                    <th>VALOR COMPRA</th>
                    <th>VALOR VENDA</th>
                    <th>ESTOQUE</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
                <c:forEach var="produto" items="${listaProduto}">
                    <tr>
                        <td>${produto.codigo}</td>
                        <td>${produto.nomeProduto}</td>
                        <td>R$ ${produto.valorCompra}</td>
                        <td>R$ ${produto.valorVenda}</td>
                        <td>${produto.quantidadeEstoque}</td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar"/>
                                <input type="hidden" name="codigo" value="${produto.codigo}"/>
                                <input type="hidden" name="nomeProduto" value="${produto.nomeProduto}"/>
                                <input type="hidden" name="valorCompra" value="${produto.valorCompra}"/>
                                <input type="hidden" name="valorVenda" value="${produto.valorVenda}"/>
                                <input type="hidden" name="quantidadeEstoque" value="${produto.quantidadeEstoque}"/>
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir"/>
                                <input type="hidden" name="codigo" value="${produto.codigo}"/>
                                <input type="hidden" name="nomeProduto" value="${produto.nomeProduto}"/>
                                <input type="hidden" name="valorCompra" value="${produto.valorCompra}"/>
                                <input type="hidden" name="valorVenda" value="${produto.valorVenda}"/>
                                <input type="hidden" name="quantidadeEstoque" value="${produto.quantidadeEstoque}"/>
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </body>
    </html>
</c:if>