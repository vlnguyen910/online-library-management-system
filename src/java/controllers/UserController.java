/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dao.UserDAO;
import dto.User;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author nguye
 */
@WebServlet(name = "UserController", urlPatterns = {"/UserController"})
public class UserController extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    private String handleLogin(HttpServletRequest request) {
        HttpSession s = request.getSession();

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        User user = userDAO.getUserForLogin(email, password);
        if (user == null) {
            request.setAttribute("MSG", "Invalid email or password");
            return "login.jsp";
        }

        if (!user.isActive()) {
            request.setAttribute("MSG", "You have been banned from this website!");
            return "login.jsp";
        }
        s.setAttribute("USER", user);
        return user.isAdmin() ? "admin.jsp" : "BookController?action=ViewNewBook";
    }

    private String handleLogout(HttpServletRequest request) {
        HttpSession s = request.getSession();
        s.invalidate();
        return "MainController?action=ViewNewBook";
    }

    private String updateProfile(HttpServletRequest request) {
        User u = (User) request.getSession().getAttribute("USER");

        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String confirm = request.getParameter("confirmPassword");

        if (confirm != null && !confirm.equals(password)) {
            request.setAttribute("MSG", "Password confrim dose not match");
            return "viewProfile.jsp";
        }

        int result = userDAO.updateProfile(u.getId(), name, password);
        if (result >= 1) {
            u.setName(name);
            u.setPassword(password);
            request.getSession().setAttribute("USER", u);
            request.setAttribute("MSG", "Update successful");
        } else {
            request.setAttribute("MSG", "Update fail");
        }
        return "viewProfile.jsp";
    }

    public String handleSignUp(HttpServletRequest request) {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirm = request.getParameter("confirm");
        
        if (userDAO.getUserByEmail(email) != null) {
            request.setAttribute("MSG", "This email is already used :(");
            return "sign_up.jsp";
        }

        if (!confirm.equals(password)) {
            request.setAttribute("MSG", "Confirm password does not match :(");
            return "sign_up.jsp";
        }

        int result = userDAO.newUser(name, email, password);
        if (result >= 1) {
            request.setAttribute("MSG", "Sign up successful! You can login now :)");
        } else {
            request.setAttribute("MSG", "Sign up failed :(");
        }

        return "sign_up.jsp";
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        String url = "login.jsp";
        switch (action) {
            case "Login":
                url = handleLogin(request);
                break;
            case "Logout":
                url = handleLogout(request);
                break;
            case "Update_Profile":
                url = updateProfile(request);
                break;
            case "Sign_Up":
                url = handleSignUp(request);
                break;
        }
        request.getRequestDispatcher(url).forward(request, response);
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
