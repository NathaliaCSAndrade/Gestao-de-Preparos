
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import DAO.PreparosDAO;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.*;


@WebServlet(name = "ControlePreparos", urlPatterns = {"/ControlePreparos"})
public class ControlePreparos extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            String option = request.getParameter("option");
            PreparosDAO prepdao = new PreparosDAO();
            Preparos prep = new Preparos();
            
            if (option.equals("CADASTRAR")){
                if (request.getParameter("txtnome").trim().isEmpty() | request.getParameter("txtdesc").trim().isEmpty() | request.getParameter("txtingredientes").trim().isEmpty() | request.getParameter("txttempo").trim().isEmpty() | request.getParameter("txtcusto").trim().isEmpty() | request.getParameter("txtvenda").trim().isEmpty()){
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
                else{
                    prep.setNome(request.getParameter("txtnome"));
                    prep.setCategoria(Categoria.valueOf(request.getParameter("txtcateg")));
                    prep.setDescricao(request.getParameter("txtdesc"));
                    prep.setIngredientes(request.getParameter("txtingredientes"));
                    prep.setTempoPreparo(request.getParameter("txttempo"));
                    prep.setPrecoCusto(Double.parseDouble(request.getParameter("txtcusto")));
                    prep.setPrecoVenda(Double.parseDouble(request.getParameter("txtvenda")));
                    prep.setLucro((prep.getPrecoVenda())-(prep.getPrecoCusto()));
                    prep.setComplexidade(Complexidade.valueOf(request.getParameter("txtcomplex")));
                    try {
                        prepdao.cadastrar(prep);
                        request.getRequestDispatcher("paginasucesso.jsp").forward(request,response);
                    }
                    catch (ClassNotFoundException | SQLException ex){
                        String msg = ("Erro:" + ex.getMessage());
                        request.setAttribute("message", msg);
                        request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                    }
                }
            }
            
            else if (option.equals("CADASTRAR NOVO PRATO")){
                request.getRequestDispatcher("cadastro.html").forward(request, response);
            }
            
            else if (option.equals("EDITAR")){
                prep.setId(Integer.parseInt(request.getParameter("txtid")));
                try {
                    prep = prepdao.consultar(prep);
                    request.setAttribute("prep", prep);
                    request.getRequestDispatcher("atualizar.jsp").forward(request, response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
            
            else if (option.equals("CONFIRMAR ATUALIZAÇÃO")){
                prep.setId(Integer.parseInt(request.getParameter("txtid")));
                prep.setNome(request.getParameter("txtnome"));
                prep.setCategoria(Categoria.valueOf(request.getParameter("txtcateg")));
                prep.setDescricao(request.getParameter("txtdesc"));
                prep.setIngredientes(request.getParameter("txtingredientes"));
                prep.setTempoPreparo(request.getParameter("txttempo"));
                prep.setPrecoCusto(Double.parseDouble(request.getParameter("txtcusto")));
                prep.setPrecoVenda(Double.parseDouble(request.getParameter("txtvenda")));
                prep.setLucro((prep.getPrecoVenda())-(prep.getPrecoCusto()));
                prep.setComplexidade(Complexidade.valueOf(request.getParameter("txtcomplex")));
                try {
                    prepdao.atualizar(prep);
                    request.getRequestDispatcher("paginasucesso.jsp").forward(request,response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
            
            else if (option.equals("EXCLUIR")){
                prep.setId(Integer.parseInt(request.getParameter("txtid")));
                try {
                    prep = prepdao.consultar(prep);
                    request.setAttribute("prep", prep);
                    request.getRequestDispatcher("exclusao.jsp").forward(request, response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
            
            else if (option.equals("DELETAR")){
                prep.setId(Integer.parseInt(request.getParameter("txtid")));
                try {
                    prepdao.deletar(prep);
                    request.getRequestDispatcher("paginasucesso.jsp").forward(request,response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
            
            else if (option.equals("CONSULTAR")){
                prep.setId(Integer.parseInt(request.getParameter("txtid")));
                try {
                    prep = prepdao.consultar(prep);
                    request.setAttribute("prep", prep);
                    request.getRequestDispatcher("resultadoconsulta.jsp").forward(request, response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
            
            else if (option.equals("LISTAR") | option.equals("VOLTAR AO INÍCIO") | option.equals("VAMOS LÁ!")){
                try {
                    List<Preparos> listagem = prepdao.consultartodos();
                    request.setAttribute("lista", listagem);
                    request.getRequestDispatcher("index.jsp").forward(request,response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
            
            else if (option.equals("FILTRAR")){
                try {
                    List<Preparos> listagem = prepdao.filtrar(Categoria.valueOf(request.getParameter("txtcateg")));
                    request.setAttribute("lista", listagem);
                    request.getRequestDispatcher("filtro.jsp").forward(request,response);
                }
                catch (ClassNotFoundException | SQLException ex){
                    String msg = ("Erro:" + ex.getMessage());
                    request.setAttribute("message", msg);
                    request.getRequestDispatcher("paginaerro.jsp").forward(request,response);
                }
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(ControlePreparos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(ControlePreparos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}
