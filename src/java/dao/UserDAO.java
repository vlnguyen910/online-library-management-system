/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import utils.DBUtil;
import utils.PasswordUtil;

/**
 *
 * @author nguye
 */
public class UserDAO {

    private final String GET_USER_FOR_LOGIN = "select [id],[name],[email],[password],[role],[status]\n"
            + "from [dbo].[users]\n"
            + "where [email] = ? and [password] = ?  COLLATE Latin1_General_CS_AS";
    private final String UPDATE_USER_INFOR = "update [dbo].[users]\n"
            + " set [name] = ?, [password] = ?, [salt] = ?\n"
            + " where [id] =?";
    private final String GET_USER_BY_EMAIL = "  select [id], [name], [email], [password] ,[role], [status], [salt]\n"
            + "  from [dbo].[users]\n"
            + "  where email = ?";
    private final String INSERT_AN_USER = "insert into [dbo].[users] (name, email, password, role, status, salt)\n"
            + "  values (?,?,?,?,?,?)";
    private final String GET_USER_BY_ID = "  select [id], [name], [email], [password] ,[role], [status], [salt]\n"
            + "  from [dbo].[users]\n"
            + "  where id = ?";

    public User getUserForLogin(String email, String password) {
        PasswordUtil pu = new PasswordUtil();
        User u = getUserByEmail(email);
        if (u != null) {
            String salt = u.getSalt();
            String dbPassword = u.getPassword();
            String hashedPassword = pu.hashPassword(password, salt);
            if (hashedPassword.equals(dbPassword)) {
                return u;
            }
        }
        return null;
    }

    public int updateProfile(int id, String name, String password) {
        int result = 0;
        Connection c = null;
        PasswordUtil pu = new PasswordUtil();
        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String salt = pu.generateSalt();
                String hashedPassword = pu.hashPassword(password, salt);

                String sql = UPDATE_USER_INFOR;
                PreparedStatement st = c.prepareStatement(sql);
                st.setString(1, name);
                st.setString(2, hashedPassword);
                st.setString(3, salt);
                st.setInt(4, id);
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

    public User getUserByEmail(String email) {
        User u = null;
        Connection c = null;
        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = GET_USER_BY_EMAIL;
                PreparedStatement st = c.prepareStatement(sql);
                st.setString(1, email);
                ResultSet table = st.executeQuery();
                if (table != null && table.next()) {
                    int id = table.getInt("id");
                    String name = table.getString("name");
                    String password = table.getString("password");
                    String status = table.getString("status");
                    String role = table.getString("role");
                    String salt = table.getString("salt");
                    u = new User(id, name, email, password, role, status, salt);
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
        return u;
    }

    public int newUser(String name, String email, String password) {
        int result = 0;
        Connection c = null;

        PasswordUtil pu = new PasswordUtil();
        String salt = pu.generateSalt();
        String hashedPassword = pu.hashPassword(password, salt);

        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = INSERT_AN_USER;
                PreparedStatement st = c.prepareStatement(sql);
                st.setString(1, name);
                st.setString(2, email);
                st.setString(3, hashedPassword);
                st.setString(4, "user");
                st.setString(5, "active");
                st.setString(6, salt);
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

    public User getUserById(int id) {
        User u = null;
        Connection c = null;
        try {
            c = DBUtil.getConnection();
            if (c != null) {
                String sql = GET_USER_BY_ID;
                PreparedStatement st = c.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet table = st.executeQuery();
                if (table != null && table.next()) {
                    String email = table.getString("email");
                    String name = table.getString("name");
                    String password = table.getString("password");
                    String status = table.getString("status");
                    String role = table.getString("role");
                    String salt = table.getString("salt");
                    u = new User(id, name, email, password, role, status, salt);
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
        return u;
    }
}
