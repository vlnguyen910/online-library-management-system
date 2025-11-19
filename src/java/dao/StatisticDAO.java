/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import dto.Book;
import utils.DBUtil;

/**
 *
 * @author nguye
 */
public class StatisticDAO {

    public int getTotalBook() {
        int result = 0;
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = "select count(*) as count from [dbo].[books]";

                Statement st = cn.createStatement();
                ResultSet table = st.executeQuery(sql);
                if (table != null && table.next()) {
                    result = table.getInt("count");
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

        return result;
    }

    public int getTotalUser() {
        int result = 0;
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = "select count(*) as count from [dbo].[users]";

                Statement st = cn.createStatement();
                ResultSet table = st.executeQuery(sql);
                if (table != null && table.next()) {
                    result = table.getInt("count");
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

        return result;
    }

    public int getCurrentlyBorrowedBooks() {
        int result = 0;
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = "select count(*) as count from [dbo].[borrow_records]";

                Statement st = cn.createStatement();
                ResultSet table = st.executeQuery(sql);
                if (table != null && table.next()) {
                    result = table.getInt("count");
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

        return result;
    }

    public ArrayList<Book> getMostBorrowBooks() {
        ArrayList<Book> result = new ArrayList<>();
        Connection cn = null;

        try {
            cn = DBUtil.getConnection();
            String sql = "select *\n"
                    + "from [dbo].[books]\n"
                    + "where id in (\n"
                    + "	select top 5 book_id\n"
                    + "	from [dbo].[borrow_records]\n"
                    + "	group by book_id\n"
                    + "	order by count(*) desc\n"
                    + ")";

            Statement st = cn.createStatement();
            ResultSet table = st.executeQuery(sql);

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

                Book book = new Book(id, title, author, isbn, category, published_year, total_copies, available_copies, status, url);
                result.add(book);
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

    public HashMap<String, Integer> getMonthlyStat() {
        HashMap<String, Integer> result = new HashMap<>();
        Connection cn = null;

        try {
            cn = DBUtil.getConnection();
            String sql = "select FORMAT([borrow_date], 'yyyy-MM') as month, COUNT(*) as borrow_count \n"
                    + "from [dbo].[borrow_records]\n"
                    + "group by FORMAT([borrow_date], 'yyyy-MM')\n"
                    + "order by month";

            Statement st = cn.createStatement();
            ResultSet table = st.executeQuery(sql);

            while (table.next()) {
                String month = table.getString("month");
                Integer count = table.getInt("borrow_count");
                result.put(month, count);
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

    public double getAverageBorrowDuration() {
        double result = 0;
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = "select avg(datediff(day, borrow_date, return_date)) as average from [dbo].[borrow_records] where return_date is not null";

                Statement st = cn.createStatement();
                ResultSet table = st.executeQuery(sql);
                if (table != null && table.next()) {
                    result = table.getDouble("average");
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

        return result;
    }

}