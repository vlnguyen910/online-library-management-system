package controllers;

import dao.BookDAO;
import dao.BorrowDAO;
import dto.Book;
import dto.BorrowRecord;
import dto.BookRequest;
import dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;

public class BorrowController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            response.sendRedirect("error.jsp");
            return;
        }

        switch (action) {
            case "ViewHistory":
                viewHistory(request, response);
                break;
            case "SendBorrowRequest":
                sendBorrowRequest(request, response);
                break;
            case "RequestBorrow":
                addToWishlist(request, response);
                break;
            case "RequestBorrowFromBookDetail":
                addToWishlistFromBookDetail(request, response);
                break;
            case "RemoveFromCart":
                removeFromCart(request, response);
                break;
            default:
                response.sendRedirect("error.jsp");
                break;
        }
    }

    private void viewHistory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("USER");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        BorrowDAO dao = new BorrowDAO();
        ArrayList<BorrowRecord> borrowHistory = dao.getBorrowHistoryByUser(user.getId());
        ArrayList<BookRequest> requestHistory = dao.getRequestHistoryByUser(user.getId());

        request.setAttribute("BORROW_HISTORY", borrowHistory);
        request.setAttribute("REQUEST_HISTORY", requestHistory);

        request.getRequestDispatcher("borrow_history.jsp").forward(request, response);
    }

    private void sendBorrowRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession();
            User us = (User) session.getAttribute("USER");
            ArrayList<Book> list = (ArrayList<Book>) session.getAttribute("CART");

            if (us != null && list != null && !list.isEmpty()) {
                BorrowDAO d = new BorrowDAO();
                int rs = d.insertBorrowRequest(us.getId(), list);
                if (rs >= 1) {
                    session.removeAttribute("CART");
                    session.setAttribute("NOFI", "Request sent successfully");
                    request.getRequestDispatcher("user.jsp").forward(request, response);
                } else {
                    request.setAttribute("ERROR", "Borrow request failed.");
                    request.getRequestDispatcher("wishlist.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("ERROR", "Cart is empty or session expired.");
                request.getRequestDispatcher("wishlist.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addToWishlist(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession();
            User us = (User) session.getAttribute("USER");

            if (us == null) {
                request.setAttribute("ERROR", "Please log in first.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            String id = request.getParameter("txtid");
            String keyword = request.getParameter("keyword");
            String field = request.getParameter("field");

            Book b = null;

            if (id != null) {
                BookDAO d = new BookDAO();
                b = d.getBook(Integer.parseInt(id.trim()));
            }

            if (b != null) {
                ArrayList<Book> list = (ArrayList<Book>) session.getAttribute("CART");

                if (list == null) {
                    list = new ArrayList<>();
                }

                boolean found = false;
                for (Book book : list) {
                    if (book.getId() == b.getId()) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    list.add(b);
                }

                session.setAttribute("CART", list);
                request.setAttribute("NOFI", "Book added to wishlist successfully.");

                // Load the search result again
                BookDAO d = new BookDAO();
                ArrayList<Book> resultList = d.searchBook(field, keyword);
                request.setAttribute("BOOK_LIST", resultList);

                request.getRequestDispatcher("search.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addToWishlistFromBookDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession();
            User us = (User) session.getAttribute("USER");

            if (us == null) {
                request.setAttribute("ERROR", "Please log in first.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            String id = request.getParameter("bookId");
            Book b = null;

            if (id != null) {
                BookDAO d = new BookDAO();
                b = d.getBook(Integer.parseInt(id.trim()));
            }

            if (b != null) {
                ArrayList<Book> list = (ArrayList<Book>) session.getAttribute("CART");

                if (list == null) {
                    list = new ArrayList<>();
                }

                boolean found = false;
                for (Book book : list) {
                    if (book.getId() == b.getId()) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    list.add(b);
                }

                session.setAttribute("CART", list);
                request.setAttribute("NOFI", "Book added to wishlist successfully.");

                request.getRequestDispatcher("MainController?action=ViewNewBook").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void removeFromCart(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession();
            ArrayList<Book> cart = (ArrayList<Book>) session.getAttribute("CART");

            if (cart != null) {
                String idRaw = request.getParameter("id");
                int id = Integer.parseInt(idRaw);

                cart.removeIf(book -> book.getId() == id);

                session.setAttribute("CART", cart);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect back to wishlist
        response.sendRedirect("wishlist.jsp"); // update with your correct JSP page
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Borrow Controller for handling borrow actions.";
    }
}
