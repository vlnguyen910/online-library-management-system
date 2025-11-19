/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Book;
import jakarta.servlet.jsp.jstl.sql.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import utils.DBUtil;

/**
 *
 * @author nguye
 */
public class BookDAO {

    private final String GET_ALL_AVAILABLE_BOOKS = "SELECT [id]\n"
            + "      ,[title]\n"
            + "      ,[author]\n"
            + "      ,[isbn]\n"
            + "      ,[category]\n"
            + "      ,[published_year]\n"
            + "      ,[total_copies]\n"
            + "      ,[available_copies]\n"
            + "      ,[status]\n"
            + "      ,[url]\n"
            + "  FROM [library_system].[dbo].[books]\n"
            + "  where available_copies >= 1;";

    public ArrayList<Book> getNewBookList() {
        ArrayList<Book> list = new ArrayList<>();
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            String sql = "SELECT * "
                    + "FROM books "
                    + "ORDER BY published_year DESC";
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("category"),
                        rs.getInt("published_year"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getString("status"),
                        rs.getString("url")
                );
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public Book getBookById(int id) {
        Book book = null;
        try {
            Connection cn = DBUtil.getConnection();
            String sql = "SELECT * "
                    + "FROM Books "
                    + "WHERE id = ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs != null && rs.next()) {
                String title = rs.getString("title");
                String author = rs.getString("author");
                String isbn = rs.getString("isbn");
                String category = rs.getString("category");
                int published_year = rs.getInt("published_year");
                int total_copies = rs.getInt("total_copies");
                int available_copies = rs.getInt("available_copies");
                String status = rs.getString("status");
                String url = rs.getString("url");

                book = new Book(id, title, author, isbn, category, published_year, total_copies, available_copies, status, url);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return book;
    }

    public ArrayList<Book> searchBook(String field, String keyword) {
        ArrayList<Book> list = new ArrayList<>();
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = "SELECT id, title, author, isbn, category, published_year, total_copies, available_copies, status, url "
                        + "FROM dbo.books "
                        + "WHERE " + field + " LIKE ?";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, "%" + keyword + "%");
                ResultSet table = st.executeQuery();
                if (table != null) {
                    while (table.next()) {
                        int id = table.getInt("id");
                        String title = table.getString("title");
                        String author = table.getString("author");
                        String isbn = table.getString("isbn");
                        String category = table.getString("category");
                        int published_year = table.getInt("published_year");
                        int total_copies = table.getInt("total_copies");
                        int available_copies = table.getInt("available_copies");
                        String status = table.getString("status");
                        String url = table.getString("url");
                        Book newBook = new Book(id, title, author, isbn, category, published_year, total_copies, available_copies, status, url);
                        list.add(newBook);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public ArrayList<Book> getBookByCategory(String category) {
        ArrayList<Book> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Books WHERE category = ? "
                    + "ORDER BY published_year DESC";
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("category"),
                        rs.getInt("published_year"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getString("status"),
                        rs.getString("url")
                );
                list.add(book);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<Book> getBooksSortedBy(String field) {
        ArrayList<Book> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Books ORDER BY " + field;
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("category"),
                        rs.getInt("published_year"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getString("status"),
                        rs.getString("url")
                ));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Book getBook(int id) {
        Book b = null;
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = "select id,title,author,isbn,category,published_year,total_copies,available_copies,status,url\n"
                        + "from dbo.books\n"
                        + "where id = ?";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet table = st.executeQuery();
                if (table != null) {
                    while (table.next()) {
                        String title = table.getString("title");
                        String author = table.getString("author");
                        String isbn = table.getString("isbn");
                        String category = table.getString("category");
                        int year = table.getInt("published_year");
                        int totol_copy = table.getInt("total_copies");
                        int available_copy = table.getInt("available_copies");
                        String status = table.getString("status");
                        String url = table.getString("url");
                        b = new Book(id, title, author, isbn, category, year, totol_copy, available_copy, status, url);

                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return b;
    }

    public ArrayList<Book> getAllAvailableBook() {
        ArrayList<Book> list = new ArrayList<>();
        Connection c = null;
        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = GET_ALL_AVAILABLE_BOOKS;
                PreparedStatement st = c.prepareStatement(sql);
                ResultSet table = st.executeQuery();

                while (table.next()) {
                    int id = table.getInt("id");
                    String title = table.getString("title");
                    String author = table.getString("author");
                    String isbn = table.getString("isbn");
                    String category = table.getString("category");
                    int year = table.getInt("published_year");
                    int totol_copy = table.getInt("total_copies");
                    int available_copy = table.getInt("available_copies");
                    String status = table.getString("status");
                    String url = table.getString("url");
                    list.add(new Book(id, title, author, isbn, category, year, totol_copy, available_copy, status, url));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (c != null) {
                    c.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return list;
    }
}
