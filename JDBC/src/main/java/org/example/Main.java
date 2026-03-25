package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/sena_ejemplo";
        String user = "root";
        String password = "12345678";

        try {
            Connection conn = DriverManager.getConnection(url,user,password);

/*
            String insertQuery = "insert into tabla1 (nombre, fecha, correo) values('nombre7', '20260324', 'prueba7@correo')";
            int rowsAffected = conn.createStatement().executeUpdate(insertQuery);
            if (rowsAffected > 0) {
                System.out.println(rowsAffected + " rows affected");
                ResultSet rs = conn.createStatement().executeQuery("select * from tabla1");
                while (rs.next()) {
                    System.out.println(rs.getString("nombre"));
                    System.out.println(rs.getString("correo"));
                    System.out.println(" ");
                }
            }

            String updateQuery = "Update tabla1 SET nombre = 'Pedro', correo = 'Pedro@email.com' WHERE id = 1";
            int rowsUpdated = conn.createStatement().executeUpdate(updateQuery);
            if (rowsUpdated > 0) {
                System.out.println(rowsUpdated + " rows updated");
                ResultSet rs = conn.createStatement().executeQuery("select * from tabla1");
                while (rs.next()) {
                    System.out.println(rs.getString("nombre"));
                    System.out.println(rs.getString("correo"));
                    System.out.println(" ");
                }
            }
*/
            String deleteQuery = "Delete from tabla1 where id >= 5";
            int rowsDeleted = conn.createStatement().executeUpdate(deleteQuery);
            if (rowsDeleted > 0) {
                System.out.println(rowsDeleted + " rows deleted");
                ResultSet rs = conn.createStatement().executeQuery("select * from tabla1");
                while (rs.next()) {
                    System.out.println(rs.getString("nombre"));
                    System.out.println(rs.getString("correo"));
                    System.out.println(" ");
                }
            }

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}