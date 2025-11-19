/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import dao.AdminDAO;
import dao.ConfigDAO;
import dao.StatisticDAO;
import dto.Book;
import dto.BookRequest;
import dto.InventoryRecord;
import dto.SystemConfig;
import dto.User;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.util.ArrayList;
import utils.FileUploadUtil;

/**
 *
 * @author nguye
 */
@WebServlet(name = "AdminController", urlPatterns = {"/AdminController"})
public class AdminController extends HttpServlet {

    private final ConfigDAO configDAO = new ConfigDAO();
    private final AdminDAO adminDAO = new AdminDAO();

    private String showConfigList(HttpServletRequest request, String url) {
        ArrayList<SystemConfig> list = configDAO.getSystemConfig();
        if (list == null) {
            request.setAttribute("MSG", "Can not get config list!");
            return url;
        }
        request.setAttribute("CONFIG_LIST", list);
        return url;
    }

    private String updateConfig(HttpServletRequest request) {
        ArrayList<SystemConfig> list = configDAO.getSystemConfig();
        int result = 0;
        for (SystemConfig sc : list) {
            String value = request.getParameter(String.valueOf(sc.getId()));
            if (value != null || !value.isEmpty()) {
                result = configDAO.updateConfigValueById(sc.getId(), value);
            }

            if (result == 0) {
                request.setAttribute("MSG", "Faild update value at config key: " + sc.getKey());
            } else {
                request.setAttribute("MSG", "Update successfully!");
            }
        }
        return showConfigList(request, "/admin_config.jsp");
    }

    private String showBookList(HttpServletRequest request) {
        ArrayList<Book> bookList = adminDAO.getBookList();
        if (bookList == null) {
            request.setAttribute("MSG", "Can not get book list!");
            return "error.jsp";
        }

        request.setAttribute("BOOK_LIST", bookList);
        return "admin_book.jsp";
    }

    private String addNewBook(HttpServletRequest request) throws IOException, ServletException {
        final String DEFAULT_STATUS = "active";
        int result = 0;
        int year = 0, copies = 0;
        String imgUrl = "";

        String id = request.getParameter("id");
        Part cover = request.getPart("cover");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String isbn = request.getParameter("isbn");
        String category = request.getParameter("category");
        String txtyear = request.getParameter("published_year");
        String txtcopies = request.getParameter("total_copies");

        if (txtyear != null) {
            year = Integer.parseInt(txtyear);
        }
        if (txtcopies != null) {
            copies = Integer.parseInt(txtcopies);
        }

        if (cover != null) {
            imgUrl = FileUploadUtil.saveFile(cover, title, request);
        }

        Book book = new Book(0, title, author, isbn, category, year, copies, copies, DEFAULT_STATUS, imgUrl);

        result = adminDAO.addBook(book);
        if (result == 0) {
            request.setAttribute("MSG", "Add book failed!");
            return "error.jsp";
        }

        return showBookList(request);
    }

    private String changeBookStatus(HttpServletRequest request) {
        String bookId = request.getParameter("id");
        int result = 0;

        result = adminDAO.softDeleteBookById(bookId);
        if (result == 0) {
            request.setAttribute("MSG", "Change book status failed!");
            return showBookList(request);
        }

        return showBookList(request);
    }

    private String updateBookInfo(HttpServletRequest request) throws IOException, ServletException {
        String id = request.getParameter("bookId");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        String year = request.getParameter("year");
        String oldUrl = request.getParameter("url");
        Part filePart = request.getPart("cover");

        String coverUrl = oldUrl;
        if (filePart != null && filePart.getSize() > 0) {
            coverUrl = FileUploadUtil.saveFile(filePart, title, request);
        }
        int result = 0;
        result = adminDAO.updateBookInfo(id, title, author, category, year, coverUrl);
        if (result == 0) {
            request.setAttribute("MSG", "Update book info failed!");
            return showBookList(request);
        }

        return showBookList(request);
    }

    private String updateInventory(HttpServletRequest request) {
        String bookId = request.getParameter("bookId");
        String updateCopiesStr = request.getParameter("update_copies");
        String description = request.getParameter("description");

        if (updateCopiesStr == null || bookId == null || description == null) {
            request.setAttribute("MSG", "Missing required parameters for inventory update.");
            return "admin_update_inventory.jsp";
        }

        int updateCopiesValue = Integer.parseInt(updateCopiesStr);
        Book book = adminDAO.getBookById(bookId);

        if (book == null) {
            request.setAttribute("MSG", "Book not found for ID: " + bookId);
            return "admin_update_inventory.jsp";
        }

        int newTotalCopies;
        switch (description) {
            case "add":
                newTotalCopies = book.getTotal_copies() + updateCopiesValue;
                break;
            case "remove":
                if (updateCopiesValue > book.getTotal_copies()) {
                    request.setAttribute("MSG", "Cannot reduce total copies below zero.");
                    return "admin_update_inventory.jsp";
                }
                newTotalCopies = book.getTotal_copies() - updateCopiesValue;
                break;
            default:
                request.setAttribute("MSG", "Invalid description for inventory update. Use 'Add' or 'Remove'.");
                return "admin_update_inventory.jsp";
        }

        adminDAO.updateInventory(bookId, newTotalCopies, description);
        adminDAO.addInventoryRecord(bookId, updateCopiesValue, description);

        request.setAttribute("MSG", "Update Inventory Successfully!");
        return showBookList(request);
    }

    private String getInventoryRecord(HttpServletRequest request) {
        ArrayList<InventoryRecord> list = adminDAO.getInventoryRecordList();
        if (list == null) {
            request.setAttribute("MSG", "Cannot get Inventory Record!");
            return "error.jsp";
        }

        request.setAttribute("LIST", list);
        return "admin_inventory_record.jsp";
    }

    private String getUserList(HttpServletRequest request) {
        ArrayList<User> list = adminDAO.getUserList();

        if (list == null) {
            request.setAttribute("MSG", "Cannot get user list!");
            return "admin_user.jsp";
        }

        request.setAttribute("USER_LIST", list);
        return "admin_user.jsp";
    }

    private String searchUser(HttpServletRequest request) throws ServletException, IOException {
        String txtsearch = request.getParameter("txtsearch");

        ArrayList list = adminDAO.getUserByEmail(txtsearch);

        request.setAttribute("txtsearch", txtsearch);
        request.setAttribute("USER_LIST", list);
        return "admin_user.jsp";
    }

    private String updateUserStatus(HttpServletRequest request) throws ServletException, IOException {
        String id = request.getParameter("id");
        int result = 0;
        result = adminDAO.updateUserStatusById(id);
        if (result == 0) {
            request.setAttribute("MSG", "Update user status failed");
            return "admin_user.jsp";
        }

        return searchUser(request);
    }

    private String getStat(HttpServletRequest request) throws ServletException, IOException {
        StatisticDAO st = new StatisticDAO();

        request.setAttribute("totalBooks", st.getTotalBook());
        request.setAttribute("totalUsers", st.getTotalUser());
        request.setAttribute("borrowedBooks", st.getCurrentlyBorrowedBooks());
        request.setAttribute("topBooks", st.getMostBorrowBooks());
        request.setAttribute("monthlyStats", st.getMonthlyStat());
        request.setAttribute("avgBorrowDuration", st.getAverageBorrowDuration());

        return "admin_dashboard.jsp";
    }

    private String viewRequest(HttpServletRequest request) throws ServletException, IOException {
        ArrayList<BookRequest> list = new ArrayList<>();
        list = adminDAO.getAllRequest();

        if (!list.isEmpty()) {
            request.setAttribute("REQUEST", list);
        } else {
            request.setAttribute("MSG", "No Request Found!");
        }
        return "admin_view_request.jsp";
    }

    private String updateStatus(HttpServletRequest request) throws ServletException, IOException {
        ArrayList<BookRequest> list = adminDAO.getAllRequest();

        for (BookRequest dbReq : list) {
            int id = dbReq.getId();
            int bookId = dbReq.getBook().getId();
            String status = request.getParameter("status_" + id);
            if (status != null && !status.equals(dbReq.getStatus())) {
                adminDAO.updateBookRequestStatus(id, status);
                if (status.equals("approved")) {
                    adminDAO.updateBookCopies(bookId);
                }
            }
        }
        return viewRequest(request);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String url = "error.jsp";
        try {
            switch (action) {
                case "getConfigList":
                    url = showConfigList(request, "admin_config.jsp");
                    break;
                case "showUpdateConfig":
                    url = showConfigList(request, "admin_update_config.jsp");
                    break;
                case "updateConfig":
                    url = updateConfig(request);
                    break;
                case "getBookList":
                    url = showBookList(request);
                    break;
                case "addBook":
                    url = addNewBook(request);
                    break;
                case "chageBookStatus":
                    url = changeBookStatus(request);
                    break;
                case "updateBookInfo":
                    url = updateBookInfo(request);
                    break;
                case "updateInventory":
                    url = updateInventory(request);
                    break;
                case "getInventoryRecord":
                    url = getInventoryRecord(request);
                    break;
                case "getUserList":
                    url = getUserList(request);
                    break;
                case "searchUser":
                    url = searchUser(request);
                    break;
                case "changeUserStatus":
                    url = updateUserStatus(request);
                    break;
                case "getStat":
                    url = getStat(request);
                    break;
                case "viewRequest":
                    url = viewRequest(request);
                    break;
                case "updateStatus":
                    url = updateStatus(request);
                    break;
                default:
                    url = "error.jsp";
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            request.getRequestDispatcher("/admin/" + url).forward(request, response);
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

}
