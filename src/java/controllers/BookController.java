/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dao.BookDAO;
import dto.Book;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

/**
 *
 * @author nguye
 */
public class BookController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            response.sendRedirect("error.jsp");
            return;
        }

        switch (action) {
            case "ViewNewBook":
                viewNewBook(request, response);
                break;

            case "Add":
                addBook(request, response);
                break;

            case "Search":
                searchBook(request, response);
                break;

            case "ViewBookDetail":
                viewBookDetail(request, response);
                break;

            case "FilterCategory":
                filterCategory(request, response);
                break;

            default:
                response.sendRedirect("error.jsp");
                break;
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

    private void viewNewBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        BookDAO dao = new BookDAO();
        ArrayList<Book> list = dao.getNewBookList();
        request.setAttribute("NEW_BOOKS", list);

        HttpSession session = request.getSession(false);
        Object user = (session != null) ? session.getAttribute("USER") : null;

        if (user != null) {
            request.getRequestDispatcher("user.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("home.jsp").forward(request, response);
        }
    }

    private void addBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Your add book logic here
        // Example: get book data, save to database, then redirect
    }

    private void searchBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String field = request.getParameter("field");
            String name = request.getParameter("keyword");
            BookDAO dao = new BookDAO();

            if (name == null || name.isEmpty()) {
                ArrayList<Book> newBooks = dao.getNewBookList(); // Load new books
                request.setAttribute("NEW_BOOKS", newBooks);
                request.setAttribute("MSG", "No data found");
                request.getRequestDispatcher("user.jsp").forward(request, response);
            } else {
                ArrayList<Book> list = dao.searchBook(field, name);
                if (list == null || list.isEmpty()) {
                    ArrayList<Book> newBooks = dao.getNewBookList(); // Load new books
                    request.setAttribute("NEW_BOOKS", newBooks);
                    request.setAttribute("NOFI", "Book not exist");
                    request.getRequestDispatcher("user.jsp").forward(request, response);
                } else {
                    request.setAttribute("BOOK_LIST", list);
                    request.getRequestDispatcher("search.jsp").forward(request, response);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void viewBookDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idString = request.getParameter("id");
        int id = Integer.parseInt(idString);

        BookDAO dao = new BookDAO();
        Book book = dao.getBookById(id);

        request.setAttribute("BOOK_DETAIL", book);
        request.getRequestDispatcher("book_detail.jsp").forward(request, response);
    }

    private void filterCategory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String category = request.getParameter("category");
        BookDAO dao = new BookDAO();

        ArrayList<Book> list;
        if (category == null || category.isEmpty()) {
            list = dao.getNewBookList(); // All books
        } else if (category.equals("Abailable")) {
            list = dao.getAllAvailableBook();
        } else {
            list = dao.getBookByCategory(category);
        }

        request.setAttribute("NEW_BOOKS", list);
        request.getRequestDispatcher("user.jsp").forward(request, response);
    }
}
