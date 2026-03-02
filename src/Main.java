
import java.sql.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args)throws ClassNotFoundException , SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers loadesd successfully!!! ");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }


        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_db", "root", "thug");
            System.out.println("Connection Established successfully!!! ");
            Scanner sc = new Scanner(System.in);
            System.out.println("Welcome to HOTEL MANAGEMENT SYSTEM");
            while (true) {
                System.out.println();
                System.out.println("1. ADD NEW RESERVATION  ");
                System.out.println("2. UPDATE RESERVATION ");
                System.out.println("3. DELETE RESERVATION ");
                System.out.println("4. VIEW ALL RESERVATION ");
                System.out.println("5. SEARCH GUEST ");
                System.out.println("0. EXIT SYSTEM ");
                System.out.println("Enter your choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1: {
                        ReserveRoom(con , sc);
                        break;
                    }
                    case 2: {
                        updateReservation( con , sc);
                        break;
                    }
                    case 3: {
                        deleteReservation( con , sc);
                        break;
                    }
                    case 4: {
                        viewAllReservation( con);
                        break;
                    }
                    case 5: {
                        searchGuest( con, sc);
                        break;
                    }
                    case 0: {
                        exit();
                        return;
                    }
                    default: {
                        System.out.println("Invalid input!!! \n TRY Again. ");
                    }
                }
            }
        }
        catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    // ADD RESERVATION

    static void ReserveRoom (Connection con, Scanner sc) throws SQLException {
        PreparedStatement ps = con.prepareStatement("insert into customers(guest_name,room_number,contact_number) values(?,?,?); ");
        System.out.println("Enter the  NAME , Room Number and CONTACT NUMBER  one-by-one : ");

        sc.nextLine();
        String guest_name = sc.nextLine();
        int room_number = sc.nextInt();
        int contact_number = sc.nextInt();


        ps.setString(1, guest_name);
        ps.setInt(2, room_number);
        ps.setInt(3, contact_number);

        int RowsAffected = ps.executeUpdate();
        if (RowsAffected > 0) {
            System.out.println("Insertion Successfully!!! \n" + RowsAffected + " Rows Affected. ");
        } else {
            System.out.println("Insertion failed!!! ");
        }
        ps.close();
    }


    //display employees
    private static void viewAllReservation (Connection con) throws SQLException {
        PreparedStatement ps = con.prepareStatement("select *from customers ;");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int cId = rs.getInt("reservation_id");
            String cName = rs.getString("guest_name");
            int croom_number= rs.getInt("room_number");
            int cContactNum = rs.getInt("contact_number");
            Timestamp date = rs.getTimestamp("reservation_date");
            System.out.println("ID: " + cId);
            System.out.println("Name: " + cName);
            System.out.println("Rooom Number: " + croom_number);
            System.out.println("Contact Number: " + cContactNum);
            System.out.println("Reservation Date: " + date);
            System.out.println("\n*******************\n");

        }
        rs.close();
        ps.close();
    }


    //update value
    private static void updateReservation (Connection con, Scanner sc) throws SQLException {
        System.out.println("Enter the reservation ID you want to update:");
        int id1=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the updated value of the guest in order(name,room_number,contact number): ");

        String guest_name=sc.nextLine();
        int room_number=sc.nextInt();
        int contactNum=sc.nextInt();


        PreparedStatement ps = con.prepareStatement("update customers set guest_name=?,room_number=?,contact_number=? where reservation_id=?");
        ps.setInt(4,id1);

        ps.setString(1,guest_name);
        ps.setInt(2,room_number);
        ps.setInt(3,contactNum);

        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Updation Successful!! \n" + rowsAffected + " Rows Affected. ");
        } else {
            System.out.println("Updation Failed!!!");
        }
        ps.close();
    }
    // DELETE Employee
    private static void deleteReservation (Connection con, Scanner sc) throws SQLException {
        System.out.println("Enter the reservation ID for DELETION! ");
        int id= sc.nextInt();
        PreparedStatement ps = con.prepareStatement("Delete from customers where reservation_id=?;");
        ps.setInt(1, id);
        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Deletion Successful!! \n" + rowsAffected + " Rows Affected. ");
        } else {
            System.out.println("Deletion Failed!!!");
        }
        ps.close();
    }

    // search Employee
    private static void searchGuest (Connection con, Scanner sc) throws SQLException {
        System.out.println("Enter the ReservationID of guest you're Looking for: ");
        int id = sc.nextInt();
        PreparedStatement ps = con.prepareStatement("select *from customers where reservation_id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            int cId = rs.getInt("reservation_id");
            String cName = rs.getString("guest_name");
            int croom_number= rs.getInt("room_number");
            int cContactNum = rs.getInt("contact_number");
            Timestamp date = rs.getTimestamp("reservation_date");
            System.out.println("ID: " + cId);
            System.out.println("Name: " + cName);
            System.out.println("Room Number: " + croom_number);
            System.out.println("Contact Number: " + cContactNum);
            System.out.println("Reservation date: " + date);
        } else {
            System.out.println("Employees not found!! ");
        }
        rs.close();
        ps.close();
    }
    // exit system
    static void exit () throws InterruptedException {
        System.out.print("Exiting System");
        int i = 5;
        while (i != 0) {
            System.out.print(".");
            Thread.sleep(1000);
            i--;
        }
        System.out.println();
        System.out.println("ThankYou For Using Our System!!!");
    }


}



