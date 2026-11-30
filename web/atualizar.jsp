<%-- 
    Document   : atualizar
    Created on : 28 de nov. de 2026, 19:20:25
    Author     : crist
--%>

<%@page import="model.Preparos"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/estilo.css">
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>ATUALIZAR</title>
    </head>
    <body>
        <form action="ControlePreparos" method="GET">
            <%Preparos prep = (Preparos) request.getAttribute("prep");
            if (prep.getNome() != null){%>
                <BR><BR><div><h1>EDITAR PREPARO</h1></div><BR><BR><BR><BR>
                ID: <%=prep.getId()%><input type="hidden" name="txtid" value="<%=prep.getId()%>"><BR>
                Nome do Prato: <input type="text" name="txtnome" value="<%=prep.getNome()%>"><BR>
                <label>Categoria:</label>
                <select name="txtcateg">
                    <option value="ENTRADA">Entrada</option>
                    <option value="PRATO_PRINCIPAL">Prato Principal</option>
                    <option value="ACOMPANHAMENTO">Acompanhamento</option>
                    <option value="SOBREMESA">Sobremesa</option>
                </select><BR>
                Descrição: <input type="text" name="txtdesc" value="<%=prep.getDescricao()%>"><BR>
                Ingredientes: <input type="text" name="txtingredientes" value="<%=prep.getIngredientes()%>"><BR>
                Tempo de Preparo: <input type="text" name="txttempo" value="<%=prep.getTempoPreparo()%>"><BR>
                Preço de Custo: <input type="text" name="txtcusto" value="<%=prep.getPrecoCusto()%>"><BR>
                Preço de Venda: <input type="text" name="txtvenda" value="<%=prep.getPrecoVenda()%>"><BR>
                <label>Complexidade:</label>
                <select name="txtcomplex">
                    <option value="BAIXA">Baixa</option>
                    <option value="MEDIA">Média</option>
                    <option value="ALTA">Alta</option>
                </select><BR><BR>
                <input type="submit" name="option" value="CONFIRMAR ATUALIZAÇÃO">
                <input type="submit" name="option" value="VOLTAR AO INÍCIO">
            <%}
            else{%>
                <h2>Produto não encontrado!</h2>
            <%}%>
        </form>
    </body>
</html>
