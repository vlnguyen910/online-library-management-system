/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Book;
import dto.BookRequest;
import dto.InventoryRecord;
import dto.User;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import utils.DBUtil;
import java.time.LocalDate;

/**
 *
 * @author nguye
 */
public class AdminDAO {

    private final String GET_BOOK_LIST = "SELECT * "
            + "FROM books ";

    private final String GET_BOOK_BY_ID = "select * \n"
            + "from [dbo].[books]\n"
            + "where [id] = ?";

    private final String ADD_BOOK = "insert [dbo].[books]\n"
            + "values (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String SOFT_DELETE = "UPDATE Books SET status = CASE "
            + "WHEN status = 'active' THEN 'inactive' "
            + "WHEN status = 'inactive' THEN 'active' "
            + "ELSE status END "
            + "WHERE id = ?";

    private final String UPDATE_BOOK = "update [dbo].[books]\n"
            + "set [title] = ?, [author] = ?, [category] = ?, [published_year] = ?, [url] = ?\n"
            + "where [id] = ?";

    private final String ADD_INVENTORY_RECORD = "insert [dbo].[inventory_record]\n"
            + "values(?, ?, ?, ?)";

    private final String UPDATE_INVENTORY = "update [dbo].[books]\n"
            + "set [total_copies] = ? "
            + "where [id] = ?";

    private final String GET_IVENTORY_RECORD_LSIT = "select * from [dbo].[inventory_record]";

    private final String GET_USER_LIST = "select * from [dbo].[users]";
    private final String GET_ALL_BOOK_REQUEST = "SELECT[id]\n"
            + "      ,[user_id]\n"
            + "      ,[book_id]\n"
            + "      ,[request_date]\n"
            + "      ,[status]\n"
            + "  FROM [library_system].[dbo].[book_requests]";
    private final String UPDATE_STATUS_REQUEST = "  update [dbo].[book_requests]\n"
            + "  set status = ?\n"
            + "  where id = ? ";

    private final String UPDATE_BOOK_COPIES = " update [dbo].[books]\n"
            + "  set available_copies = available_copies-1\n"
            + "  where id = ?";

    public ArrayList<Book> getBookList() {
        ArrayList<Book> list = new ArrayList<>();
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            String sql = GET_BOOK_LIST;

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

    public Book getBookById(String id) {
        Book book = null;
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            String sql = GET_BOOK_BY_ID;
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, id);
            ResultSet rs = st.executeQuery();
            if (rs != null && rs.next()) {
                book = new Book(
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
        return book;
    }

    public int addBook(Book book) {
        int result = 0;
        Connection cn = null;

        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = ADD_BOOK;
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, book.getTitle());
                st.setString(2, book.getAuthor());
                st.setString(3, book.getIsbn());
                st.setString(4, book.getCategory());
                st.setInt(5, book.getPublished_year());
                st.setInt(6, book.getTotal_copies());
                st.setInt(7, book.getTotal_copies());
                st.setString(8, book.getStatus());
                st.setString(9, book.getUrl());

                result = st.executeUpdate();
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
        return result;
    }

    public int softDeleteBookById(String id) {
        int result = 0;
        Connection cn = null;

        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = SOFT_DELETE;

                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, id);
                result = st.executeUpdate();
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
        return result;
    }

    public int updateBookInfo(String id, String title, String author, String category, String year, String url) {
        int result = 0;
        Connection cn = null;

        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = UPDATE_BOOK;

                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, title);
                st.setString(2, author);
                st.setString(3, category);
                st.setString(4, year);
                st.setString(5, url);
                st.setString(6, id);
                result = st.executeUpdate();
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
        return result;
    }

    public int addInventoryRecord(String bookId, int updateCopies, String desc) {
        int result = 0;
        Connection cn = null;
        LocalDate date = LocalDate.now();

        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = ADD_INVENTORY_RECORD;
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, bookId);
                st.setDate(2, java.sql.Date.valueOf(date));
                st.setInt(3, updateCopies);
                st.setString(4, desc);
                result = st.executeUpdate();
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
        return result;
    }

    public int updateInventory(String bookId, int updateCopies, String desc) {
        int result = 0;
        Connection cn = null;
        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = UPDATE_INVENTORY;
                PreparedStatement st = cn.prepareStatement(sql);
                st.setInt(1, updateCopies);
                st.setString(2, bookId);
                result = st.executeUpdate();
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
        return result;
    }

    public ArrayList<InventoryRecord> getInventoryRecordList() {
        ArrayList<InventoryRecord> list = new ArrayList<>();
        Connection cn = null;
        try {
            cn = DBUtil.getConnection();
            String sql = GET_IVENTORY_RECORD_LSIT;
            PreparedStatement st = cn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                InventoryRecord ir = new InventoryRecord(
                        rs.getInt("id"),
                        getBookById(rs.getString("book_id")),
                        rs.getDate("create_date"),
                        rs.getInt("update_copies"),
                        rs.getString("description"));
                list.add(ir);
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

    public ArrayList<User> getUserList() {
        ArrayList<User> list = new ArrayList<>();
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = GET_USER_LIST;

                Statement st = cn.createStatement();
                ResultSet table = st.executeQuery(sql);
                while (table.next()) {
                    int id = table.getInt("id");
                    String name = table.getString("name");
                    String email = table.getString("email");
                    String password = table.getString("password");
                    String role = table.getString("role");
                    String status = table.getString("status");
                    String salt = table.getString("salt");
                    User user = new User(id, name, email, password, role, status, salt);
                    list.add(user);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close(); // close connection
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return list;
    }

    public ArrayList<User> getUserByEmail(String emailSearch) {
        ArrayList<User> list = new ArrayList<>();
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = "select [id],[name],[email],[password],[role],[status]\n"
                        + "from [dbo].[users]\n"
                        + "where [email] Like ?"; // query and excute query

                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, "%" + emailSearch + "%");
                ResultSet table = st.executeQuery();
                while (table.next()) { // read data in table
                    int id = table.getInt("id");
                    String email = table.getString("email");
                    String name = table.getString("name");
                    String password = table.getString("password");
                    String role = table.getString("role");
                    String status = table.getString("status");
                    String salt = table.getString("salt");
                    User user = new User(id, name, email, password, role, status, salt);
                    list.add(user);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close(); // close connection
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return list;
    }

    public int updateUserStatusById(String id) {
        int result = 0;
        Connection cn = null;

        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = "UPDATE Users SET status = CASE "
                        + "WHEN status = 'active' THEN 'blocked' "
                        + "WHEN status = 'blocked' THEN 'active' "
                        + "ELSE status END "
                        + "WHERE id = ?";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, id);
                result = st.executeUpdate();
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
        return result;
    }

    public ArrayList<BookRequest> getAllRequest() {
        ArrayList<BookRequest> list = new ArrayList<>();
        UserDAO userDao = new UserDAO();
        Connection c = null;

        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = GET_ALL_BOOK_REQUEST;
                PreparedStatement st = c.prepareStatement(sql);
                ResultSet rs = st.executeQuery();

                while (rs.next()) {
                    int id = rs.getInt("id");
                    int user = rs.getInt("user_id");
                    int book = rs.getInt("book_id");
                    Date requestDate = rs.getDate("request_date");
                    String status = rs.getString("status");
                    User u = userDao.getUserById(user);
                    Book b = getBookById(String.valueOf(book));
                    list.add(new BookRequest(id, u, b, requestDate, status));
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

    public int updateBookRequestStatus(int id, String status) {
        int result = 0;
        Connection c = null;

        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = UPDATE_STATUS_REQUEST;
                PreparedStatement st = c.prepareStatement(sql);
                st.setString(1, status);
                st.setInt(2, id);
                result = st.executeUpdate();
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

        return result;
    }

    public int updateBookCopies(int id) {
        int result = 0;
        Connection c = null;
        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = UPDATE_BOOK_COPIES;
                PreparedStatement st = c.prepareStatement(sql);
                st.setInt(1, id);
                result = st.executeUpdate();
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
        return result;
    }
}
