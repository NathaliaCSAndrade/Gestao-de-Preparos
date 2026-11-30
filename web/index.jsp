<%-- 
    Document   : index
    Created on : 23 de nov. de 2026, 19:51:51
    Author     : crist
--%>

<%@page import="model.Preparos"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/estilo.css">
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Projeto Restaurante CRUD</title>
        
    </head>
    <body>
        <form action="ControlePreparos" method="GET">
            <BR><BR><div><h1>CONTROLE DE PREPAROS</h1></div><BR><BR><BR><BR>
            <%List<Preparos> listagem = (List<Preparos>) request.getAttribute("lista");%>
            Consultar por ID:<input type="text" name="txtid"><input type="hidden" name="option" value="CONSULTAR"><button type="submit"><img src="images/busca.png" width="15" height="15"></button><BR>
        </form>
        <form action="ControlePreparos" method="GET">
            <label>Filtrar por Categoria:</label>
            <select name="txtcateg">
                <option value="ENTRADA">Entrada</option>
                <option value="PRATO_PRINCIPAL">Prato Principal</option>
                <option value="ACOMPANHAMENTO">Acompanhamento</option>
                <option value="SOBREMESA">Sobremesa</option>
            </select><input type="hidden" name="option" value="FILTRAR"><button type="submit"><img src="images/filtro.png" width="15" height="15"></button>
        </form>
        <form action="ControlePreparos" method="GET">
            <BR><table border="2">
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
                <%for (Preparos prep: listagem){%>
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
                        <td align="center"><a href="/ProjetoCRUD/ControlePreparos?option=EXCLUIR&txtid=<%=prep.getId()%>"><img src="images/lixeira.png" width="25" height="25"></a></td>
                        <td align="center"><a href="/ProjetoCRUD/ControlePreparos?option=EDITAR&txtid=<%=prep.getId()%>"><img src="images/editar.png" width="25" height="25"></a></td>
                    </tr>
                <%}%>
            </table><BR><BR>
            <input type="submit" name="option" value="CADASTRAR NOVO PRATO">
        </form>
    </body>
</html>
