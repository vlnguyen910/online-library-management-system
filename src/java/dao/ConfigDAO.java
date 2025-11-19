
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import dto.SystemConfig;
import utils.DBUtil;

/**
 *
 * @author nguye
 */
public class ConfigDAO {

    private final String GET_CONFIG_LIST = "select [id], [config_key], [config_value], [description]\n"
            + "from [dbo].[system_config]";

    private final String GET_CONFIG_BY_ID = "select [id], [config_key], [config_value], [description]\n"
            + "from [dbo].[system_config]\n"
            + "where [id] = ?";

    private final String UPDATE_VALUE_CONFIG = "update [dbo].[system_config]\n"
            + "set [config_value] = ?\n"
            + "where [id] = ?";

    public ArrayList<SystemConfig> getSystemConfig() {
        ArrayList<SystemConfig> result = new ArrayList<>();
        Connection cn = null;

        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = GET_CONFIG_LIST; // query and excute query

                Statement st = cn.createStatement();
                ResultSet table = st.executeQuery(sql);
                while (table.next()) { // read data in table
                    int id = table.getInt("id");
                    String configKey = table.getString("config_key");
                    String configValue = table.getString("config_value");
                    String desc = table.getString("description");

                    SystemConfig config = new SystemConfig(id, configKey, configValue, desc);
                    result.add(config);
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

    public SystemConfig getCofigById(int id) {
        SystemConfig result = null;
        Connection cn = null;
        try {
            cn = DBUtil.getConnection(); // connect with db
            if (cn != null) {
                String sql = GET_CONFIG_BY_ID; // query and excute query

                PreparedStatement st = cn.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet table = st.executeQuery();
                if (table != null && table.next()) { // read data in table
                    String configKey = table.getString("config_key");
                    String configValue = table.getString("config_value");
                    String desc = table.getString("description");

                    result = new SystemConfig(id, configKey, configValue, desc);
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

    public int updateConfigValueById(int id, String value) {
        int result = 0;
        Connection cn = null;

        try {
            // connect with db
            cn = DBUtil.getConnection();
            if (cn != null) {
                String sql = UPDATE_VALUE_CONFIG;
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, value);
                st.setInt(2, id);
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
}
