/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.BorrowRecord;
import dto.BookRequest;
import dto.Book;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import utils.DBUtil;

/**
 *
 * @author nguye
 */
public class BorrowDAO {

    public ArrayList<BorrowRecord> getBorrowHistoryByUser(int userId) {
        ArrayList<BorrowRecord> list = new ArrayList<>();
        try {
            Connection cn = DBUtil.getConnection();
            String sql = "SELECT b.id, b.book_id, b.borrow_date, b.due_date, b.return_date, b.status, "
                    + "bk.title, bk.author, bk.isbn, bk.category, bk.published_year, "
                    + "bk.total_copies, bk.available_copies, bk.status AS book_status, bk.url "
                    + "FROM borrow_records b JOIN Books bk ON b.book_id = bk.id "
                    + "WHERE b.user_id = ? ORDER BY b.borrow_date DESC";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs != null && rs.next()) {
                int id = rs.getInt("id");
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String isbn = rs.getString("isbn");
                String category = rs.getString("category");
                int publishedYear = rs.getInt("published_year");
                int totalCopies = rs.getInt("total_copies");
                int availableCopies = rs.getInt("available_copies");
                String bookStatus = rs.getString("book_status");
                String url = rs.getString("url");

                Book book = new Book(bookId, title, author, isbn, category, publishedYear, totalCopies, availableCopies, bookStatus, url);

                BorrowRecord record = new BorrowRecord(id, null, book, rs.getDate("borrow_date"), rs.getDate("due_date"), rs.getDate("return_date"), rs.getString("status"));
                list.add(record);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<BookRequest> getRequestHistoryByUser(int userId) {
        ArrayList<BookRequest> list = new ArrayList<>();
        try {
            Connection cn = DBUtil.getConnection();
            String sql = "SELECT r.id, r.book_id, r.request_date, r.status, "
                    + "bk.title, bk.author, bk.isbn, bk.category, bk.published_year, "
                    + "bk.total_copies, bk.available_copies, bk.status AS book_status, bk.url "
                    + "FROM book_requests r JOIN Books bk ON r.book_id = bk.id "
                    + "WHERE r.user_id = ? ORDER BY r.request_date DESC";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs != null && rs.next()) {
                int id = rs.getInt("id");
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String isbn = rs.getString("isbn");
                String category = rs.getString("category");
                int publishedYear = rs.getInt("published_year");
                int totalCopies = rs.getInt("total_copies");
                int availableCopies = rs.getInt("available_copies");
                String bookStatus = rs.getString("book_status");
                String url = rs.getString("url");

                Book book = new Book(bookId, title, author, isbn, category, publishedYear, totalCopies, availableCopies, bookStatus, url);

                BookRequest request = new BookRequest(id, null, book, rs.getDate("request_date"), rs.getString("status"));
                list.add(request);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int insertBorrowRequest(int userId, ArrayList<Book> books) {
        int result = 0;
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            if (cn != null) {
                cn.setAutoCommit(false); // Start transaction
                String sql = "INSERT INTO book_requests(user_id, book_id, request_date, status) VALUES (?, ?, ?, ?)";
                for (Book book : books) {
                    String date=new Date(System.currentTimeMillis()).toString();
                    PreparedStatement ps = cn.prepareStatement(sql);
                    ps.setInt(1, userId);
                    ps.setInt(2, book.getId());
                    ps.setString(3, date);
                    ps.setString(4, "pending");
                    result += ps.executeUpdate();
                }
                cn.commit(); // Commit transaction if all inserts are successful
            }
        } catch (Exception e) {
            try {
                if (cn != null) {
                    cn.rollback(); // Roll back on failure
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.setAutoCommit(true);
                    cn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

}
