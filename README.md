# Complaint Management System

A Java-based web application for managing complaints submitted by users. The system supports separate USER, STAFF, and ADMIN roles, complaint handling, staff assignment, and complaint communication.

## Technology Stack

- Java 21
- Java Servlets 4.0.1 and JSP
- JSTL 1.2
- JDBC
- MySQL
- Apache Tomcat 9
- Eclipse IDE (Dynamic Web Project)

This is a **non-Maven Eclipse web project**. Dependencies are included as JAR files under `src/main/webapp/WEB-INF/lib`; there is no `pom.xml`.

## Main Features

### User
- Register and log in.
- Submit complaints and view complaint information.
- Track complaint status.
- Communicate about complaints where messaging is available.
- Submit feedback where supported.

### Staff
- Log in using a staff account.
- View complaints assigned to the staff member.
- Update the status of assigned complaints.
- Communicate with users about complaints where messaging is available.

### Admin
- Log in using an administrator account.
- View and manage complaints.
- Assign complaints to staff members.
- Manage complaint status.

> Available screens and actions depend on the current implementation and database records.

## Requirements

Install the following before running the application:

1. JDK 21.
2. Apache Tomcat 9.
3. MySQL Server and MySQL Workbench (or another MySQL client).
4. Eclipse IDE for Enterprise Java and Web Developers (or Eclipse with Java and Web Tools Platform support).

## Libraries

The project already includes these dependency JAR files in `src/main/webapp/WEB-INF/lib/`:

- `jstl-1.2.jar`
- `mysql-connector-j-9.7.0.jar`

The Servlet API is supplied by the configured Apache Tomcat 9 runtime in Eclipse. Do not copy a separate Servlet API JAR into `WEB-INF/lib`, as that can cause conflicts.

## Database Setup

1. Start MySQL.
2. Create or select the database:

   ```sql
   CREATE DATABASE complaint_management;
   USE complaint_management;
   ```

3. Create the application's base tables using the database schema supplied with your project or the schema already used in your environment.

   **Important:** This project archive does not include a complete initial database schema. The application expects its existing tables (including `users` and `complaints`) to be present. The migration below does not create the entire database.

4. Run the staff-assignment migration after the base schema exists:

   ```sql
   SOURCE path/to/database/migrations/001_create_complaint_assignments.sql;
   ```

   Alternatively, open `database/migrations/001_create_complaint_assignments.sql` in MySQL Workbench and execute it against `complaint_management`.

## Database Connection

The application reads its database connection settings from environment variables:

- `CMS_DB_URL` — optional; defaults to `jdbc:mysql://localhost:3306/complaint_management`
- `CMS_DB_USER` — optional; defaults to `root`
- `CMS_DB_PASSWORD` — required

You can alternatively provide JVM system properties:

- `cms.db.url`
- `cms.db.user`
- `cms.db.password`

Set the password in your local run configuration or environment. Do not commit database credentials to source control or place them in this README.

## Admin and Staff Accounts

The application uses both the account's stored database role and the email suffix for privileged logins:

- Admin: email must end in `@admin.com`, and the database role must be `ADMIN`.
- Staff: email must end in `@staff.com`, and the database role must be `STAFF`.
- Regular user: use an ordinary email address and the database role `USER`.

Public registration must not be used to create ADMIN or STAFF accounts.

To provision an initial admin or staff account, use the project's `com.cms.util.AccountProvisioner` utility from Eclipse as a Java Application after configuring the database and compiling the project.

Example program arguments:

```text
ADMIN "Administrator Name" name@admin.com
STAFF "Staff Member Name" name@staff.com
```

The utility prompts for a password and stores it using the application's password-hashing format. Do not expose this utility as a public web endpoint. If an account already exists, use that account rather than attempting to register the same email again.

## Import and Run in Eclipse (Without Maven)

1. Extract `Complaint_Management_System_Non_Maven.zip`.
2. Open Eclipse and choose **File → Import → General → Existing Projects into Workspace**.
3. Browse to the extracted `COMPLAINT_MANAGEMENT_SYSTEM` folder.
4. Select the project and click **Finish**.
5. Confirm that the project uses **JDK 21**: right-click project → **Properties → Java Build Path → Libraries**.
6. Confirm the project has the **Dynamic Web Module 4.0** facet: right-click project → **Properties → Project Facets**. The project is configured for Java 21 and Tomcat 9.
7. In **Properties → Targeted Runtimes**, select your configured **Apache Tomcat 9** runtime. If it is not listed, add it through **Window → Show View → Servers → New → Server**.
8. Check that `jstl-1.2.jar` and `mysql-connector-j-9.7.0.jar` are present under `src/main/webapp/WEB-INF/lib`.
9. Configure `CMS_DB_URL`, `CMS_DB_USER`, and `CMS_DB_PASSWORD` in the Tomcat server launch environment, or provide the corresponding JVM system properties.
10. In the **Servers** view, right-click Tomcat → **Add and Remove**, add this project, and start the server.
11. Open:

   ```text
   http://localhost:8080/COMPLAINT_MANAGEMENT_SYSTEM/
   ```

If you change the project's context root in Eclipse, use the updated context root in the URL.

## Project Structure

```text
COMPLAINT_MANAGEMENT_SYSTEM/
├── .settings/
├── database/
│   └── migrations/
│       └── 001_create_complaint_assignments.sql
├── src/
│   └── main/
│       ├── java/
│       │   └── com/cms/
│       │       ├── bootstrap/
│       │       ├── controller/
│       │       ├── dao/
│       │       ├── exceptions/
│       │       ├── filter/
│       │       ├── model/
│       │       ├── service/
│       │       └── util/
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── lib/
│           │   ├── views/
│           │   └── web.xml
│           ├── css/
│           └── JSP pages
├── .project
└── .classpath
```

## Important Notes

- This is an Eclipse Dynamic Web Project and does not use Maven or `pom.xml`.
- The included SQL migration creates the complaint-to-staff assignment table only; it does not create the complete application schema.
- Configure the database password locally. Do not publish credentials.
- The email suffix is not a replacement for role-based authorization; both the stored role and email suffix are checked for privileged accounts.
- The project includes CSRF checks for selected privileged state-changing actions. Other legacy POST actions should be reviewed before production deployment.
- The project includes file-content validation utilities, but the current archive does not include a complete attachment-upload workflow that invokes those checks.
- Test the application with your actual database and Tomcat configuration before demonstration or deployment.

## License

Add the license and attribution details required by your institution or project owner, if applicable.
