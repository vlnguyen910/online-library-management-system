/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;

/**
 *
 * @author nguye
 */
@MultipartConfig
public class MainController extends HttpServlet {

    private final HashMap<String, String> routes = new HashMap<>();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        routes.put("home", "home.jsp");
        routes.put("userHome", "user.jsp");
        routes.put("View_Profile", "viewProfile.jsp");
        routes.put("LoginPage", "login.jsp");
        routes.put("Sign_UpPage", "sign_up.jsp");
        
        //admin route
        routes.put("getConfigList", "AdminController");
        routes.put("showUpdateConfig", "AdminController");
        routes.put("updateConfig", "AdminController");
        routes.put("getBookList", "AdminController");
        routes.put("addBook", "AdminController");
        routes.put("chageBookStatus", "AdminController");
        routes.put("updateBookInfo", "AdminController");
        routes.put("updateInventory", "AdminController");
        routes.put("getInventoryRecord", "AdminController");
        routes.put("getUserList", "AdminController");
        routes.put("searchUser", "AdminController");
        routes.put("changeUserStatus", "AdminController");
        routes.put("getStat", "AdminController");
        routes.put("viewRequest", "AdminController");
        routes.put("updateStatus","AdminController");
        
        routes.put("Login", "UserController");
        routes.put("Logout", "UserController");
        routes.put("Sign_Up", "UserController");
        
        routes.put("Update_Profile", "UserController");
        routes.put("ViewNewBook", "BookController?action=ViewNewBook");
        routes.put("ViewBookDetail", "BookController");
        routes.put("FilterCategory", "BookController");
      

        routes.put("Search", "BookController");
        routes.put("RequestBorrow", "BorrowController");
        routes.put("SendBorrowRequest", "BorrowController"); 
        routes.put("ViewHistory", "BorrowController");
        routes.put("RequestBorrowFromBookDetail", "BorrowController");
        routes.put("RemoveFromCart","BorrowController");

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            //set welcome page
            action = "ViewNewBook";
        }
        String destination = routes.getOrDefault(action, "error.jsp");

        request.getRequestDispatcher(destination).forward(request, response);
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
        processRequest(request, response);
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
        processRequest(request, response);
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
