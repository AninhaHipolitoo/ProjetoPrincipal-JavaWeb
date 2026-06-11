<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%-- Biblioteca jstl --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Cidades</title>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Cidade</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoCidade" value="${codigoCidade}"/>
            <p><label>Nome da Cidade:</label> <input type="text" name="nomeCidade" value="${nomeCidade}" size="40"/></p>
            <p><label>UF:</label> <input type="text" name="ufCidade" value="${ufCidade}" size="2" maxlength="2"/></p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="9

                       cancelar">
            </form>

        <h2>${mensagem}</h2>
        
        
        <c:if test="${not empty listaCidade}"> <%-- Mostrar o cabeçalho --%>
            <table border="1">
                <tr>
                    <th>CÓDIGO</th>
                    <th>CIDADE</th>
                    <th>UF</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
                <c:forEach var="cidade" items="${listaCidade}">
                    <tr>
                        <td>${cidade.codigoCidade}</td>
                        <td>${cidade.nomeCidade}</td>
                        <td>${cidade.ufCidade}</td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar"/>
                                <input type="hidden" name="codigoCidade" value="${cidade.codigoCidade}"/>
                                <input type="hidden" name="nomeCidade" value="${cidade.nomeCidade}"/>
                                <input type="hidden" name="ufCidade" value="${cidade.ufCidade}"/>
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir"/>
                                <input type="hidden" name="codigoCidade" value="${cidade.codigoCidade}"/>
                                <input type="hidden" name="nomeCidade" value="${cidade.nomeCidade}"/>
                                <input type="hidden" name="ufCidade" value="${cidade.ufCidade}"/>
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
    </body>
</html>