# Hotel Reservation System (Java + MySQL)

This is a simple **Hotel Reservation System** built using **Java, JDBC, and MySQL**.  
It allows users to manage hotel reservations through a console-based interface.

---

## 📌 Features
- Reserve a Room (Add new reservation)
- View Reservations (List all reservations)
- Get Room Number by Guest Name
- Update Reservations (Update guest name, room, or contact number)
- Delete Reservations (Remove a reservation)
- Exit the System

---

## 🛠️ Technologies Used
- **Java (JDK 8 or above)**
- **JDBC (Java Database Connectivity)**
- **MySQL (Database)**
- **Eclipse/IntelliJ/VS Code** (any Java IDE)

---

## 🗄️ Database Setup
1. Open MySQL and create a database:
   ```sql
   CREATE DATABASE world;
   USE world;
Create the reservations table:

CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(100) NOT NULL,
    room_number INT NOT NULL,
    contact_number VARCHAR(15) NOT NULL,
    reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
⚙️ Configuration
Update your MySQL username and password in the Java file:

static final String url = "jdbc:mysql://localhost:3306/world";
static final String username = "root";       // Your MySQL username
static final String password = "soumik108";  // Your MySQL password
▶️ How to Run
Clone or download this repository.

Import the project into your IDE.

Make sure the MySQL database is running.

Add the MySQL JDBC Driver (mysql-connector-java-x.x.x.jar) to your project’s classpath.

Run the HotelReservationSystem.java file.

📖 Example Usage
----------------------------------------------
HOTEL RESERVATION SYSTEM
1. RESERVE A ROOM
2. VIEW RESERVATIONS
3. GET ROOM NUMBER
4. UPDATE RESERVATIONS
5. DELETE RESERVATIONS
0. EXIT
-----------------------------------------------
Choose an option: 1

Enter guest name: John Doe
Allot a room number: 101
Enter guest phone number: 9876543210
Reservation Successful!
🚀 Future Enhancements
Add a web frontend (Spring Boot + React/JSP).

Implement user authentication (Admin/Customer).

Integrate payment gateway for bookings.

Deploy on a server (AWS, Heroku, etc.).

👨‍💻 Author
Soumik Saha

B.Tech CSE | Aspiring Software Developer | Passionate about Technology
