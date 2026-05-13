# Hotel Management Full-Stack Web Application Prototype 🏨☕

## 📌 Project Overview
This project contains the full-stack Java and Spring Boot code for a Hotel Management web application. It was built as a group project to accompany our [Hotel Booking Relational Architecture](https://github.com) database design.

The application was built by following a professional web development course framework to connect a clean web user interface directly to a local PostgreSQL database container.

---

### 🛠️ The 5-Tier System Structure

The application is split into 5 clear, organized layers so that code remains easy to maintain, understand, and update:

#### 🎨 1. User Interface Layer (`src/main/resources`)
Handles everything the user sees and interacts with on their web browser:
* **Webpage Templates (`/templates`):** Contains the HTML pages (`booking_form.html`, `displayRooms.html`) that dynamically show database information to the guest.
* **Reusable Layouts (`/layouts`):** Contains files like `commonHeader.html` and `commonFooter.html`. This ensures we do not repeat code across different webpages.
* **Interactivity Scripts (`/static/js`):** Run background processes (like `room_search.js`) to handle button clicks and search features instantly.
* **Visual Styling (`/static/css`):** Holds our custom `styles.css` sheet to make sure fonts, colors, and button boxes look uniform across the app.

#### 🎛️ 2. Request Handling Layer (`/controllers`)
Acts as the front desk of the application. It receives incoming web commands from the browser and directs them to the correct internal server folder:
* 🔐 **Login Controls:** `LoginController`, `RegistrationController` — Manages secure user logins.
* 🏨 **Hotel Controls:** `HotelRestController`, `RoomRestController` — Manages hotel information and room inventories.
* 👥 **User Profiles:** `CustomerRestController`, `EmployeeRestController` — Manages customer details and employee accounts.

#### 🧠 3. Business Logic Layer (`/services`)
Acts as the central brain of the application. This layer holds the actual business rules entirely separate from web page routing or database connections:
* **Core Rules Processing:** Services like `BookingService` handle logic, such as checking if a customer is eligible to rent a room or calculating pricing rates.
* **Polymorphic Interfaces:** Every service uses a blueprint interface file (`BookingServiceInterface`). This makes it easy for developers to swap how the business logic operates without breaking other parts of the app.

#### 🗄️ 4. Data Access Layer (`/data`)
Handles communication with our PostgreSQL database tier, separating raw data paths from the business brain:
* **The DAO Pattern:** Uses special objects (`BookingDAO`, `CustomerDAO`) to isolate database tasks cleanly.
* **Spring Boot helper (JdbcTemplate):** We used Spring's built-in `JdbcTemplate` to run database commands. Instead of writing dozens of lines of repetitive setup code to open and close server paths, `JdbcTemplate` does it automatically in a single line. 
* **Built-in Security:** Our database scripts use parameterized query blocks (`WHERE room_id=?`). This works with `JdbcTemplate` to automatically clean up user inputs, completely blocking security threats like **SQL Injection attacks**.
* **Spring Repositories:** Uses default repo scripts (`BookingRepository`) to automate basic database tasks like saving, updating, and deleting records.

#### 📦 5. Data Mapping Layer (`/models`)
Acts as a translator. It takes raw database rows coming out of PostgreSQL and converts them into strongly typed Java objects that our server code can easily read:
* **Java Models:** Files like `Booking.java` shape the incoming data fields securely.
* **Row Mappers:** Conversion tools (`BookingMapper.java`) that read individual lines of data and bundle them cleanly into organized Java blocks.

---

### 🔍 Future Improvements (What We Learned)

While the structural folder setup follows excellent design guidelines, our final prototype ran into technical connection errors when we tried to launch it. 

Reflecting on the code, our system ran into blockers because **we did not test each file individually (Unit Testing)** before combining everything together. This provided crucial engineering lessons:

1. **Testing Early is Critical:** We built all 5 layers perfectly but waited until the very end to launch the project. When a database driver error occurred, finding the exact line causing the crash was very difficult.
2. **Why Isolated Testing Matters:** In real company environments, code must be tested piece-by-piece using testing frameworks like JUnit. This ensures each function works on its own before you connect it to an external database.
3. **Database Setup Configuration:** Our backend configuration settings had minor typos that mismatched our PostgreSQL database parameters, which caused the application to crash on startup. This taught us to verify connection paths on day one.

---

### 🚀 Our Modern Engineering Takeaway
Because of this project experience, our software development workflow now focuses on:
* Verifying database connection lines before writing extensive business logic.
* Double-checking data structures to ensure the frontend data perfectly matches backend expectations.
* Prioritizing code quality, clear system logging, and careful stepwise testing over fast, untested coding.
