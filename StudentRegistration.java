import java.sql.*;
import java.util.Scanner;

public class StudentRegistration {

    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "root"; // change if your password is different

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected");

            while(true){
                System.out.println("\n1.Insert Student");
                System.out.println("2.View Students");
                System.out.println("3.Update Student");
                System.out.println("4.Delete Student");
                System.out.println("5.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch(ch){

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        String insert = "INSERT INTO students VALUES(?,?,?,?)";
                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setInt(1,id);
                        ps.setString(2,name);
                        ps.setString(3,course);
                        ps.setString(4,email);

                        ps.executeUpdate();
                        System.out.println("Student Added Successfully");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM students");

                        while(rs.next()){
                            System.out.println(
                                rs.getInt("id")+" "+
                                rs.getString("name")+" "+
                                rs.getString("course")+" "+
                                rs.getString("email")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID to update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String newcourse = sc.nextLine();

                        String update = "UPDATE students SET course=? WHERE id=?";
                        PreparedStatement ps2 = con.prepareStatement(update);

                        ps2.setString(1,newcourse);
                        ps2.setInt(2,uid);

                        ps2.executeUpdate();
                        System.out.println("Student Updated");
                        break;

                    case 4:
                        System.out.print("Enter Student ID to delete: ");
                        int did = sc.nextInt();

                        String delete = "DELETE FROM students WHERE id=?";
                        PreparedStatement ps3 = con.prepareStatement(delete);

                        ps3.setInt(1,did);
                        ps3.executeUpdate();

                        System.out.println("Student Deleted");
                        break;

                    case 5:
                        System.exit(0);
                }
            }

        } catch(Exception e){
            System.out.println(e);
        }
    }
}