# 🚚 Transportation Resource Management System (TRMS)

An elegant, robust, and feature-rich JavaFX-based desktop application designed for streamlined transportation logistics, resource scheduling, tracking, and management. Leveraging a seamless, automatic **H2 Database fallback** (compatible with **Oracle Database** backend), the system coordinates interactions between **Admins**, **Customers**, **Drivers**, and **Vehicles** right out of the box with zero external configuration required.

---

## 🖼️ Application Preview

Behold the sleek and user-friendly interface of the Transportation Resource Management System. 

<div align="center">
  <img src="screenshot.PNG" alt="TRMS Dashboard Screenshot" width="85%" style="border-radius: 10px; box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15); margin: 20px 0;"/>
  <p><i>Figure 1: Main interface and login dashboard</i></p>
</div>


---

## 🌟 Key Features

*   **👥 Role-Based Authentication:** Dynamic login panels for **Administrators**, **Customers**, and **Drivers**, each loading custom dashboards.
*   **📊 Comprehensive Admin Console:** 
    *   Add, update, and delete customer and driver profiles.
    *   Register and manage vehicles (make, model, license plate).
    *   Track and view system-wide logs, billing records, and manufacturing centres.
*   **💼 Customer Dashboard:** View assigned drivers, real-time driver contact details, vehicle information, and track active deliveries.
*   **🛣️ Driver Dashboard:** View assigned customer details, delivery addresses, navigation status, and log vehicle assignments.
*   **🔄 Automated Database Triggers:**
    *   **Auto-Driver Assignment:** When a customer registers, an available driver is dynamically assigned using advanced SQL triggers.
    *   **Safety Constraints:** Triggers prevent driver assignment without a valid vehicle.
*   **📈 Intelligent Views:** Pre-compiled SQL views (e.g., `Customer_View`, `Driver_View`, `Order_Status_View`) optimize reporting and response times.

---

## 🛠️ Technology Stack

*   **Frontend:** JavaFX (UI elements & layouts designed with FXML)
*   **Styling:** Vanilla CSS (`application.css`)
*   **Backend & Logic:** Java SE 17+
*   **Database:** H2 Database (Auto-resilient local fallback) OR Oracle Database (XE / Enterprise Edition)
*   **IDE Support:** Eclipse IDE with Eclipse JavaFX tools (`e(fx)clipse`)

---

## 🗄️ Database Setup & Configuration

This project is configured with a hybrid database layer inside [DatabaseConnection.java](file:///c:/Users/hp/OneDrive/Desktop/Transport-management-system/src/application/DatabaseConnection.java):

### 1. Embedded H2 Database (Resilient Mode - No Setup Required!)
By default, if the application detects that your Oracle database is offline, it will automatically connect to a local **H2 Database** (`jdbc:h2:./tms_db`).
*   On the very first launch, it dynamically reads [DBSproject.sql](file:///c:/Users/hp/OneDrive/Desktop/Transport-management-system/DBSproject.sql) and seeds the entire database schema!
*   All data is stored locally and persists across runs.

### 2. Production Oracle Database Mode
If you wish to use your Oracle instance, it will connect to:
*   **URL:** `jdbc:oracle:thin:@localhost:1521:xe`
*   **Username:** `SYSTEM`
*   **Password:** `Oracle_1`

To seed the Oracle DB, run the [DBSproject.sql](file:///c:/Users/hp/OneDrive/Desktop/Transport-management-system/DBSproject.sql) script in SQL Developer or SQL*Plus:
```sql
@DBSproject.sql
```

### 3. Default Login Credentials
Once the database is successfully seeded, you can log in using these default credentials:

| Role | Username | Password |
| :--- | :--- | :--- |
| **Administrator** | `areeba` | `mom` |
| **Customer** | `cus1` | `cus123` <br> `cus2` / `cus456` |
| **Driver** | `dri1` | `dri123` <br> `dri2` / `dri456` |

---

## 🚀 How to Run the Project

### Method A: Eclipse IDE (Recommended)

1.  **Clone / Download** this repository to your local machine.
2.  **Import to Eclipse:**
    *   Open Eclipse IDE.
    *   Go to **File** ➡️ **Import...** ➡️ **General** ➡️ **Existing Projects into Workspace**.
    *   Browse to the project directory and click **Finish**.
3.  **Configure JavaFX SDK:**
    *   Download the **JavaFX SDK** from [openjfx.io](https://openjfx.io/).
    *   Right-click the project in Eclipse ➡️ **Properties** ➡️ **Java Build Path** ➡️ **Libraries**.
    *   Select **Modulepath** ➡️ **Add External JARs...**
    *   Navigate to your downloaded JavaFX SDK `/lib` directory and add all the `.jar` files.
4.  **Add Oracle JDBC Driver / H2 Driver:**
    *   Right-click project ➡️ **Properties** ➡️ **Java Build Path** ➡️ **Libraries**.
    *   Under **Modulepath**, click **Add External JARs...** and add `h2-2.2.224.jar` (located at the root folder of this project) or your Oracle JDBC driver jar.
5.  **Configure Run Configurations:**
    *   Right-click [Main.java](file:///c:/Users/hp/OneDrive/Desktop/Transport-management-system/src/application/Main.java) ➡️ **Run As** ➡️ **Run Configurations...**
    *   Go to the **Arguments** tab.
    *   In the **VM arguments** text field, add the following (replace path with your actual JavaFX SDK lib directory):
        ```text
        --module-path "C:\path-to-your-javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml
        ```
    *   Click **Apply** and then **Run**.

---

### Method B: Command Line Interface (CLI)

1.  **Run with H2 Local Database (Immediate Launcher):**
    Simply execute this command from the root of the project to launch the application:
    ```bash
    java --module-path "C:\Users\hp\.m2\repository\org\openjfx\javafx-base\17.0.10\javafx-base-17.0.10-win.jar;C:\Users\hp\.m2\repository\org\openjfx\javafx-controls\17.0.10\javafx-controls-17.0.10-win.jar;C:\Users\hp\.m2\repository\org\openjfx\javafx-fxml\17.0.10\javafx-fxml-17.0.10-win.jar;C:\Users\hp\.m2\repository\org\openjfx\javafx-graphics\17.0.10\javafx-graphics-17.0.10-win.jar;h2-2.2.224.jar;bin" --add-modules javafx.controls,javafx.fxml,java.sql -m tms/application.Main
    ```

---

## 🛠️ Troubleshooting

*   **Database Connection Exception (`java.sql.SQLException`):**
    *   *Cause:* The Oracle database service is not running, or credentials are wrong, and H2 initialization failed.
    *   *Fix:* Make sure the H2 jar `h2-2.2.224.jar` is in your runtime module-path, or start your Oracle Services (e.g. `OracleServiceXE` and `OracleOraDB21Home1TNSListener` via Windows Services Manager).
*   **JavaFX Runtime Components Missing:**
    *   *Cause:* JavaFX is not native to JDK since version 11.
    *   *Fix:* Make sure you supplied the correct `--module-path` and `--add-modules` arguments to the VM configuration.

---
