import java.sql.*;
import java.util.*;


public class HotelReservationSystem {
    static final String url="jdbc:mysql://localhost:3306/world";
    static final String username="root";
    static final String password="soumik108";
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			System.out.println("class not found");
		}
		try(Connection conn=DriverManager.getConnection(url,username,password);
			Scanner sc = new Scanner(System.in)){
			while(true) {
				System.out.println("----------------------------------------------");
				System.out.println("HOTEL RESERVATION SYSTEM");
				System.out.println("1. RESERVE A ROOM");
				System.out.println("2. VIEW RESERVATIONS");
				System.out.println("3. GET ROOM NUMBER");
				System.out.println("4. UPDATE RESERVATIONS");
				System.out.println("5.DELETE RESERVATIONS");
				System.out.println("0.EXIT");
				System.out.println("-----------------------------------------------");
				System.out.println("choose an option");
				
				int choice = sc.nextInt();
				if(choice==1) {
					reservation(conn,sc);
				}
				else if(choice==2){
					viewReservations(conn,sc);
				}
				else if(choice==3){
					getRoomNumber(conn,sc);
				}
				else if(choice==4){
					updateReservations(conn,sc);
				}
				else if(choice==5){
					deleteReservations(conn,sc);
				}else {
					exit();
					break;
				}	
			}
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}
//		catch(InterruptedException e) {
//			System.out.println(e.getMessage());
//		}

	}
	private static void reservation(Connection conn,Scanner sc) {
		try {
			System.out.print("Enter guest name: ");
			sc.nextLine();
			String guestName=sc.nextLine();
			System.out.print("allot a room number: ");
			int guestRoom=sc.nextInt();
			System.out.print("Enter guest phone number: ");
			String guestNumber=sc.next();
			String command="insert into reservations(guest_name, room_number, contact_number)values('"+guestName+"', " + guestRoom + ", '"+ guestNumber +"');";
			try(Statement st=conn.createStatement()){
				int rows=st.executeUpdate(command);
				if(rows>0) {
					System.out.println("Reservation Successful!");
				}else {
					System.out.println("Reservation Failed");
				}
			}
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	private static void viewReservations(Connection conn,Scanner sc) {
		String command="select * from reservations;";
		try(Statement st=conn.createStatement()){
			ResultSet rs=st.executeQuery(command);
			while(rs.next()) {
				int rsv_id=rs.getInt("reservation_id");
				String g=rs.getString("guest_name");
				int room=rs.getInt("room_number");
				String phone=rs.getString("contact_number");
				String date=rs.getString("reservation_date");
				System.out.println("| reservation_id | guest name | contact number | reservation date | ");
				System.out.println(" | "+rsv_id+" | "+g+" | "+room+" | "+phone+" | "+date);
			}
		}
	catch(SQLException e) {
		System.out.println(e.getMessage());
	}

	}
	private static void getRoomNumber(Connection conn, Scanner sc) {
//		System.out.println("Enter reservation date (YYYY-MM-DD): ");
//		sc.nextLine();
//		String x=sc.nextLine();
		System.out.println("Enter the name");
		sc.nextLine();
		String y=sc.nextLine();
		String command = "SELECT * FROM reservations WHERE guest_name='" + y + "'";
		try(Statement st=conn.createStatement()){
			ResultSet rs=st.executeQuery(command);
			if(rs.next()) {
				int rsv_id=rs.getInt("reservation_id");
				String g=rs.getString("guest_name");
				int room=rs.getInt("room_number");
				String phone=rs.getString("contact_number");
				String date=rs.getString("reservation_date");
				System.out.println(rsv_id+" | "+g+" | "+room+" | "+phone+" | "+date);
				System.out.println("room number is: "+room);
			}
			else {
				System.out.println("No Record Found");
			}
		}
	catch(SQLException e) {
		System.out.println(e.getMessage());
	}
	}
	private static void updateReservations(Connection conn, Scanner sc) {
	    System.out.println("What do you want to update?");
	    System.out.println("Press 1 for updating guest name");
	    System.out.println("Press 2 for updating guest room number");
	    System.out.println("Press 3 for updating guest contact number");

	    int update = sc.nextInt();
	    System.out.print("Enter the guest id: ");
	    sc.nextLine();
	    int id = sc.nextInt();

	    String command = null; // declare outside

	    if (update == 1) {
	        System.out.print("Enter the new name: ");
	        sc.nextLine();
	        String n = sc.nextLine();
	        command = "UPDATE reservations SET guest_name='" + n + "' WHERE reservation_id=" + id;
	    } 
	    else if (update == 2) {
	        System.out.print("Enter the new room number: ");
	        sc.nextLine();
	        int n = sc.nextInt();
	        command = "UPDATE reservations SET room_number=" + n + " WHERE reservation_id=" + id;
	    } 
	    else if (update == 3) {
	        System.out.print("Enter the new contact number: ");
	        sc.nextLine();
	        String n = sc.nextLine();
	        command = "UPDATE reservations SET contact_number='" + n + "' WHERE reservation_id=" + id;
	    }

	        try (Statement st = conn.createStatement()) {
	            int count = st.executeUpdate(command);
	            if (count > 0) {
	                System.out.println("Update Successful!");
	            } else {
	                System.out.println("No Record Found");
	            }
	        } catch (SQLException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	private static void deleteReservations(Connection conn, Scanner sc) {
		System.out.print("Enter the guest id you want to delete: ");

	    int del = sc.nextInt();

	    
	      String command = " delete from reservations where reservation_id=" + del ;

	        try (Statement st = conn.createStatement()) {
	            int count = st.executeUpdate(command);
	            if (count > 0) {
	                System.out.println("Delete Successful!");
	            } else {
	                System.out.println("No Record Found to delete");
	            }
	        } catch (SQLException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	private static void exit() {
		System.out.println("Exiting system");
		int i=5;
		while(i!=0) {
			System.out.println(".");
			i--;
		}
		System.out.println("Thank you for Using Hotel Reservation System!!!");
	}}
	
	

	

