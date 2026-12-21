# Complaint Management System

A Java-based web application developed to manage complaints submitted by users. The system provides separate access for USER, STAFF, and ADMIN roles, allowing users to submit and track complaints, staff members to handle assigned complaints, and administrators to manage the complaint-handling process.

## Technology Stack

- Java 21
- Java Servlets 4.0.1
- JSP (JavaServer Pages)
- JSTL 1.2
- JDBC
- MySQL
- Apache Tomcat 9
- Eclipse IDE (Dynamic Web Project)
 Required dependency JAR files are included in `src/main/webapp/WEB-INF/lib/`.

## Main Features

### 1. User Module

- Register and log in.
- Submit new complaints.
- View submitted complaints.
- Track complaint status.
- Communicate about complaints where messaging is available.
- Submit feedback where supported.

### 2. Staff Module

- Log in using a staff account.
- View complaints assigned to the staff member.
- Update the status of assigned complaints.
- Communicate with users about complaints where messaging is available.

### 3. Admin Module

- Log in using an administrator account.
- View and monitor complaints.
- Assign complaints to staff members.
- Manage complaint status.
- Delete resolved complaints, where the delete functionality is configured.

### Admin CRUD Operations

The administrator supports complaint-management CRUD operations:

| Operation | Description |
|---|---|
| Create | Assign complaints to staff members. |
| Read | View and monitor submitted complaints. |
| Update | Update complaint status and staff assignments. |
| Delete | Delete resolved complaints only. |

**Note:** This describes complaint-management CRUD, not complete CRUD operations for user and staff accounts. Available actions depend on the current implementation.

## Application Requirements

Install the following software before running the project:

1. JDK 21
2. Apache Tomcat 9
3. MySQL Server
4. MySQL Workbench or another MySQL client
5. Eclipse IDE for Enterprise Java and Web Developers, or Eclipse with Java and Web Tools Platform support

## Project Libraries

The required dependency JAR files are included in:

`src/main/webapp/WEB-INF/lib/`

Included libraries:

- `jstl-1.2.jar`
- `mysql-connector-j-9.7.0.jar`

The Servlet API is provided by the configured Apache Tomcat 9 runtime. A separate Servlet API JAR should not be added to `WEB-INF/lib`, as it may cause conflicts.

## Database Setup

1. Start the MySQL server.
2. Create the database:

   ```sql
   CREATE DATABASE complaint_management;
   USE complaint_management;
   ```

3. Create the application's base tables using the database schema supplied separately or the schema already used in your environment.

   **Important:** This project archive does not include a complete initial database schema. The application expects its existing tables, including `users` and `complaints`, to be present.

4. Run the staff-assignment migration after creating the base tables:

   ```sql
   SOURCE path/to/database/migrations/001_create_complaint_assignments.sql;
   ```

   Alternatively, open `database/migrations/001_create_complaint_assignments.sql` in MySQL Workbench and execute it against the `complaint_management` database.

**Note:** The migration creates the complaint-to-staff assignment table only. It does not create the complete application database.

## Database Connection Configuration

The application reads database connection details through environment variables:

| Variable | Description |
|---|---|
| `CMS_DB_URL` | Database connection URL |
| `CMS_DB_USER` | MySQL username |
| `CMS_DB_PASSWORD` | MySQL password |

Default database URL:

```text
jdbc:mysql://localhost:3306/complaint_management
```

The application also supports JVM system properties:

- `cms.db.url`
- `cms.db.user`
- `cms.db.password`

Configure the database password locally in your environment or Tomcat launch configuration. Never upload database credentials to GitHub.

## Admin and Staff Account Setup

The application uses both the stored database role and email suffix for privileged logins.

- **Admin:** Email must end with `@admin.com`, and the database role must be `ADMIN`.
- **Staff:** Email must end with `@staff.com`, and the database role must be `STAFF`.
- **Regular User:** Uses an ordinary email address and the database role `USER`.

Public registration must not be used to create ADMIN or STAFF accounts.

To create an initial admin or staff account, use the utility:

`com.cms.util.AccountProvisioner`

Run it from Eclipse as a Java Application after configuring the database.

Example program arguments:

```text
ADMIN "Administrator Name" name@admin.com
STAFF "Staff Member Name" name@staff.com
```

The utility prompts for a password and stores it using the application's password-hashing format.

Do not expose this utility as a public web endpoint.

## Import and Run in Eclipse (Without Maven)

1. Extract `Complaint_Management_System`.
2. Open Eclipse.
3. Select **File → Import → General → Existing Projects into Workspace**.
4. Browse to the extracted `COMPLAINT_MANAGEMENT_SYSTEM` folder.
5. Select the project and click **Finish**.
6. Verify the JDK configuration:
   - Right-click the project.
   - Select **Properties → Java Build Path → Libraries**.
   - Confirm JDK 21 is configured.
7. Verify the project facets:
   - Open **Properties → Project Facets**.
   - Confirm Dynamic Web Module 4.0.
8. Configure Apache Tomcat 9:
   - Open **Properties → Targeted Runtimes**.
   - Select Apache Tomcat 9.
   - If unavailable, add it through the Servers view.
9. Verify that the required JAR files are present under `src/main/webapp/WEB-INF/lib`.
10. Configure `CMS_DB_URL`, `CMS_DB_USER`, and `CMS_DB_PASSWORD` in the Tomcat server launch environment, or provide the corresponding JVM system properties.
11. Open the **Servers** view.
12. Right-click Tomcat and select **Add and Remove**.
13. Add the project and start the server.
14. Open the application in your browser:

   ```text
   http://localhost:8080/COMPLAINT_MANAGEMENT_SYSTEM/
   ```

If you change the project's context root in Eclipse, use the updated context root in the URL.

## Project Structure

```text
COMPLAINT_MANAGEMENT_SYSTEM/
│
├── .settings/
│   └── Eclipse project settings
│
├── .gitignore
├── .project
├── .classpath
├── README.md
│
├── database/
│   └── migrations/
│       └── 001_create_complaint_assignments.sql
│
└── src/
    └── main/
        │
        ├── java/
        │   └── com/
        │       └── cms/
        │           ├── bootstrap/
        │           ├── controller/
        │           ├── dao/
        │           ├── exceptions/
        │           ├── filter/
        │           ├── model/
        │           ├── service/
        │           └── util/
        │
        └── webapp/
            ├── WEB-INF/
            │   ├── lib/
            │   ├── views/
            │   └── web.xml
            │
            ├── css/
            └── JSP pages
```
## Output Screenshots

### Home Page
![Home Page](https://drive.google.com/file/d/1uVBHuc3jUj8eJZ48oJxdQzSrWSX3g9zQ/view?usp=sharing)

### Login Page
![Login Page](https://drive.google.com/uc?export=view&id=1Nojsu05j2F4IfznhtKOL_uoukBFIpyEq)

### User Dashboard
![Home Page](https://drive.google.com/uc?export=view&id=1kS0z5O5z9GnIz5mUU6FiM9JHx3CdkxQq)

### Admin Dashboard
![Admin Dashboard](https://drive.google.com/uc?export=view&id=1Bkd5j8KppCyNB-6pdL8bOwGej9kwvBDr)

### Staff Dashboard
![Home Page](https://drive.google.com/uc?export=view&id=13BFXVWYAXqOUpHM-HRGKagN9sSO6vbbw)

## Important Notes

- The required dependency JAR files are included in the project.
- The SQL migration creates only the complaint-assignment table, not the complete application schema.
- Database credentials must be configured locally and must not be committed to source control.
- Privileged account access checks both the stored database role and the email suffix.
- CSRF checks are implemented for selected privileged state-changing actions. Other legacy POST actions should be reviewed before production deployment.
- File-content validation utilities are included, but the current archive does not contain a complete attachment-upload workflow that invokes those checks.
- Test the application with your actual MySQL database and Tomcat configuration before demonstration or deployment.

## Project Credits

**Presented by:** G. Tejaswini  
**Training Institute:** Codegnan  
**Program:** Java Full Stack Trainee  
**Project Guide:** Sathya Sir

