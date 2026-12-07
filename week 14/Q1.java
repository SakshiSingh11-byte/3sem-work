import java.sql.*;

class Q1 {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
        Statement st = con.createStatement();

        st.executeUpdate("CREATE TABLE Employee (id INT, age INT, name VARCHAR(30), salary INT)");

        st.executeUpdate("INSERT INTO Employee VALUES (1, 25, 'Ali', 30000)");
        st.executeUpdate("INSERT INTO Employee VALUES (2, 30, 'Sara', 45000)");
        st.executeUpdate("INSERT INTO Employee VALUES (3, 28, 'Rahul', 38000)");
        st.executeUpdate("INSERT INTO Employee VALUES (4, 35, 'Neha', 52000)");
        st.executeUpdate("INSERT INTO Employee VALUES (5, 40, 'Imran', 60000)");

        st.executeUpdate("DELETE FROM Employee WHERE id = 2");
        st.executeUpdate("DELETE FROM Employee WHERE id = 4");

        ResultSet rs = st.executeQuery("SELECT * FROM Employee");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getInt(2) + " " + rs.getString(3) + " " + rs.getInt(4));
        }

        con.close();
    }
}