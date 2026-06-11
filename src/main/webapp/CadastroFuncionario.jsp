<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%-- Biblioteca jstl --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Funcionarios</title>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Funcionario</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoFuncionario" value="${codigoFuncionario}"/>
            <p><label>Nome do Funcionario:</label> <input type="text" name="nomeFuncionario" required="" value="${nomeFuncionario}" size="40"/></p>
            <p><label>Nascimento:</label> <input type="text" name="nascimento" value="${nascimento}" size="2" maxlength="2"/></p>
            <p><label>Salário:</label> <input type="number" name="salario" value="${salario}" size="2" maxlength="2"/></p>
            <p><label>Cidade</label>
                <select name="cidadeFuncionario">
                    <c:forEach var="cidade" items="${listaCidade}"> 
                        <option value="${cidade.codigoCidade}">${cidade.nomeCidade}</option>
                    </c:forEach>
                    
                </select>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="9

                       cancelar">
            </form>

        <h2>${mensagem}</h2>
        
        
        <c:if test="${not empty listaFuncionario}"> <%-- Mostrar o cabeçalho --%>
            <table border="1">
                <tr>
                    <th>CÓDIGO</th>
                    <th>Funcionario</th>
                    <th>UF</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
                <c:forEach var="Funcionario" items="${listaFuncionario}">
                    <tr>
                        <td>${Funcionario.codigoFuncionario}</td>
                        <td>${Funcionario.nomeFuncionario}</td>
                        <td>${Funcionario.ufFuncionario}</td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar"/>
                                <input type="hidden" name="codigoFuncionario" value="${Funcionario.codigoFuncionario}"/>
                                <input type="hidden" name="nomeFuncionario" value="${Funcionario.nomeFuncionario}"/>
                                <input type="hidden" name="ufFuncionario" value="${Funcionario.ufFuncionario}"/>
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir"/>
                                <input type="hidden" name="codigoFuncionario" value="${Funcionario.codigoFuncionario}"/>
                                <input type="hidden" name="nomeFuncionario" value="${Funcionario.nomeFuncionario}"/>
                                <input type="hidden" name="ufFuncionario" value="${Funcionario.ufFuncionario}"/>
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
    </body>
</html>