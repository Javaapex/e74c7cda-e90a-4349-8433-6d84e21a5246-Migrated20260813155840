# Employee Management JSP - Java 8 + Maven + Open Liberty

A deliberately legacy-style Java web application for learning/modernization work.

## Stack
- JDK 8
- Maven
- Java EE 8 APIs (`javax.*`)
- JSP 2.3
- JSTL 1.2
- Servlet 4.0
- Open Liberty
- WAR packaging
- MVC-style Servlet -> Service -> JSP flow

## Demo login
Username: admin
Password: admin123

## Run from terminal

Prerequisites:
1. JDK 8 installed and JAVA_HOME points to it.
2. Maven installed, or use the Maven Wrapper if you add one.
3. Internet access for Maven dependencies and the Liberty runtime.

Build:
`mvn clean package`

Run Liberty:
`mvn liberty:dev`

Open:
`http://localhost:9080/employee-management/login.jsp`

## Eclipse
Import as:
File -> Import -> Maven -> Existing Maven Projects

Select the project folder.

Configure Eclipse JDK:
Window -> Preferences -> Java -> Installed JREs -> add/select JDK 8.

Right-click project -> Maven -> Update Project.

For running, the simplest method is to use Eclipse's Terminal view and run:
`mvn liberty:dev`

Stop with Ctrl+C.

## Important
This sample intentionally uses older JSP/Java EE 8 (`javax.*`) APIs rather than modern Jakarta EE (`jakarta.*`) APIs, because it is intended as a legacy migration practice project.

The application uses in-memory employee data, so no database setup is required. This keeps the first setup simple. A JDBC/MySQL version can be added later.
