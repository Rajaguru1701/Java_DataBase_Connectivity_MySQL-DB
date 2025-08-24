import java.sql.*;
import java.util.*;


public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws SQLException {

        System.out.println("Welcome to JDBC demo....project");
        System.out.println("This is simple CRUD operation with SQL database...");
        String url = "jdbc:mysql://localhost:3306/student?useSSL=false";
        String pass = "raja17012005";
        String user = "root";
        boolean flag = true;
        while (flag)
        {
            System.out.println("Student Management..");
            System.out.println("Enter what operation you want to perform..");
            System.out.println("1.Add Student Details");
            System.out.println("2.Update Student Details");
            System.out.println("3.Delete Student Details");
            System.out.println("4.View Student Details");
            int choice = sc.nextInt();
            switch (choice)
            {
                case 1:
                    insert(url,user,pass);
                    break;
                case 2:
                    update(url,user,pass);
                    break;
                case 3:
                    delete(url,user,pass);
                    break;
                case 4:
                    display(url,user,pass);
                    break;
                default:
                    flag = false;
                    break;
            }
        }
    }

    private static void display(String url, String user, String pass) throws SQLException {
        Connection conn = DriverManager.getConnection(url, user, pass);
        String selectSql = "select * from student_details";
        PreparedStatement ps = conn.prepareStatement(selectSql);
        System.out.println("--------------------------------------");
        System.out.printf("%-5s | %-20s | %-5s| %n", "Id", "Name", "CGPA");
        System.out.println("--------------------------------------");
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("student_name");
                double marks = rs.getDouble("cgpa");
                System.out.printf("%-5d | %-20s | %-5.2f| %n", id, name, marks);
            }
            System.out.println("--------------------------------------");
        }

    }
    private static void delete(String url, String user, String pass) throws SQLException {
        Connection conn = DriverManager.getConnection(url, user, pass);
        System.out.println("Enter what student id you want to delete...");
        int id = sc.nextInt();
        String deleteSQL = "DELETE FROM student_details WHERE id = ?";
        PreparedStatement st = conn.prepareStatement(deleteSQL);
        st.setInt(1,id);
        st.executeUpdate();
        System.out.println("Deleted Successfully");
    }

    private static void update(String url, String user, String pass) throws SQLException {
        Connection conn = DriverManager.getConnection(url, user, pass);
        System.out.println("Enter what student id you want to update...");
        int id = sc.nextInt();
        System.out.println("1. Name ");
        System.out.println("2. CGPA ");
        System.out.println("3. Id ");
        System.out.println("Enter which field you want to update : ");
        int n = sc.nextInt();
        String updateNameSql = "UPDATE student_details SET student_name = ? WHERE id = ?";
        String updateCgpaSql = "UPDATE student_details SET cgpa = ? WHERE id = ?";
        String updateIdSql = "UPDATE student_details SET id = ? WHERE id = ?";
        switch (n)
        {
            case 1:
                updateParticular(updateNameSql,id,conn,"name");
                break;
            case 2:
                updateParticular(updateCgpaSql,id,conn,"cgpa");
                break;
            case 3:
                updateParticular(updateIdSql,id,conn,"id");
                break;
            default:
                break;
        }
    }

    private static void insert(String url,String user,String pass) throws SQLException {
        System.out.println("Enter ID : ");
        int num = sc.nextInt();
        System.out.println("Enter name : ");
        String name = sc.next();
        System.out.println("Enter cgpa : ");
        double mark = sc.nextDouble();
        System.out.println("Enter section : ");
        String sec = sc.next();
        String insertSql = "INSERT INTO student_details(id,student_name, cgpa,section) VALUES (?, ?, ?, ?)";
        Connection conn = DriverManager.getConnection(url, user, pass);
        PreparedStatement st = conn.prepareStatement(insertSql);
        st.setInt(1,num);
        st.setString(2,name);
        st.setDouble(3,mark);
        st.setString(4,sec);
        st.executeUpdate();
        System.out.println("Entered Data is Successfully stored in DataBase");
        conn.close();
    }
    private static void updateParticular(String query,int id,Connection conn,String field) throws SQLException {
        if(field.equals("id"))
        {
            System.out.println("Enter wanted updated new id");
            int idNum  = sc.nextInt();
            PreparedStatement st = conn.prepareStatement(query);
            st.setInt(1,idNum);
            st.setInt(2,id);
            st.executeUpdate();
        }
        else if(field.equals("name"))
        {
            System.out.println("Enter wanted updated new name :");
            String name  = sc.next();
            PreparedStatement st = conn.prepareStatement(query);
            st.setString(1,name);
            st.setInt(2,id);
            st.executeUpdate();
        }
        else {
            System.out.println("Enter wanted updated new name :");
            double mark  = sc.nextDouble();
            PreparedStatement st = conn.prepareStatement(query);
            st.setDouble(1,mark);
            st.setInt(2,id);
            st.executeUpdate();
        }
        System.out.println("Updated Successfully");
    }
}