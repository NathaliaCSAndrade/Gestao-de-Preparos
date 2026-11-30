<%-- 
    Document   : resultadoconsulta
    Created on : 27 de nov. de 2026, 22:14:41
    Author     : crist
--%>

<%@page import="model.Preparos"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/estilo.css">
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>CONSULTA</title>
    </head>
    <body>
        <form action="ControlePreparos" method="GET">
        <BR><BR><h1>CONTROLE DE PREPAROS</h1><BR><BR><BR><BR>
        <%Preparos prep = (Preparos) request.getAttribute("prep");
        if (prep.getNome() != null){%>
            <table border="2">
                    <tr>
                        <th>ID</th>
                        <th>Nome do Prato</th>
                        <th>Categoria</th>
                        <th>Descrição</th>
                        <th>Ingredientes</th>
                        <th>Tempo de Preparo</th>
                        <th>Preço de Custo</th>
                        <th>Preço de Venda</th>
                        <th>Lucro</th>
                        <th>Complexidade</th>
                        <th>EXCLUIR</th>
                        <th>EDITAR</th>
                    </tr>
                    <tr>
                        <td><%=prep.getId()%></td>
                        <td><%=prep.getNome()%></td>
                        <td><%=prep.getCategoria().toString()%></td>
                        <td><%=prep.getDescricao()%></td>
                        <td><%=prep.getIngredientes()%></td>
                        <td><%=prep.getTempoPreparo()%></td>
                        <td><%=prep.getPrecoCusto()%></td>
                        <td><%=prep.getPrecoVenda()%></td>
                        <td><%=prep.getLucro()%></td>
                        <td><%=prep.getComplexidade().toString()%></td>
                        <td align="center"><a href="/ProjetoCRUD/ControlePreparos?option=DELETAR&txtid=<%=prep.getId()%>"><img src="images/lixeira.png" width="25" height="25"></a></td>
                        <td align="center"><a href="/ProjetoCRUD/ControlePreparos?option=EDITAR&txtid=<%=prep.getId()%>"><img src="images/editar.png" width="25" height="25"></a></td>
                    </tr>
            </table><BR><BR>
        <%}
        else{%>
            <h2>Produto não encontrado!<h2>
        <%}%>
        <input type="submit" name="option" value="VOLTAR AO INÍCIO">
        </form>
    </body>
</html>
