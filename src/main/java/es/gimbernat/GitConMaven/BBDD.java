package es.gimbernat.GitConMaven;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;


public class BBDD {
    private Connection conn;

    public boolean init() {
        try {
            Properties p = loadPropertiesFile();
            if (p == null)
                return false;
            String strConn = (String) p.get("db.string_connection");
            conn = DriverManager.getConnection(strConn);
            return true;
        } catch (SQLException e) {
            showError(e);
            unLoad();
            return false;
        }
    }

    public boolean insertEmployee(Employee emp) {
        try {
            PreparedStatement ps = conn.prepareStatement("insert into empleados(nombre, salario) "+
            "values (?, ?)");
            ps.setString(1, emp.getNombre());
            ps.setDouble(2,  emp.getSalario());
            ps.execute();
            return true;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateEmployee(Employee emp) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "update empleados set nombre = ?, salario = ? where id = ?");
            ps.setString(1, emp.getNombre());
            ps.setDouble(2, emp.getSalario());
            ps.setInt(3, emp.getId());
            ps.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "delete from empleados where id = ?");
            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Employee> consEmployees() {
        ArrayList<Employee> empleados = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(
                    "select id, nombre, salario from empleados");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("salario"));
                empleados.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return empleados;
    }

    public void showError(SQLException e) {
        System.out.println("Mensaje de error: " + e.getMessage());
        System.out.println("SQLState: " + e.getSQLState());
        System.out.println("VendorError: " + e.getErrorCode());
    }

    public void unLoad() {
        try {
            if (conn != null)
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Properties loadPropertiesFile() {
        Properties p = new Properties();
        try {
            InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream("config.properties");
            p.load(resourceAsStream);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return p;
    }

    public boolean insertDepartamento(Departamento dep) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "insert into departamentos(nombre, localidad) values (?, ?)");
            ps.setString(1, dep.getNombre());
            ps.setString(2, dep.getLocalidad());
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean updateDepartamento(Departamento dep) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "update departamentos set nombre = ?, localidad = ? where id = ?");
            ps.setString(1, dep.getNombre());
            ps.setString(2, dep.getLocalidad());  // ← localidad
            ps.setInt(3, dep.getId());
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean deleteDepartamento(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "delete from departamentos where id = ?");
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean selectAllDepartamentos() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "select * from departamentos");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Departamento dep = new Departamento(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("localidad")  // ← localidad
                );
                System.out.println(dep);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

}
