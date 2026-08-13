**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

#### Employee.java

* `Employee(int id, String name, String department, String email, String role, double salary, String status)`
	+ Assert: `id`, `name`, `department`, `email`, `role`, `salary`, `status` are correctly set
* `getId()`, `getName()`, `getDepartment()`, `getEmail()`, `getRole()`, `getSalary()`, `getStatus()`
	+ Assert: return correct values
* `setId(int id)`, `setName(String name)`, `setDepartment(String department)`, `setEmail(String email)`, `setRole(String role)`, `setSalary(double salary)`, `setStatus(String status)`
	+ Assert: set correct values

#### EmployeeService.java

* `getAll()`
	+ Assert: returns list of employees
* `findById(int id)`
	+ Assert: returns employee with matching id, or null if not found
* `add(Employee employee)`
	+ Assert: adds employee to list
* `update(Employee updated)`
	+ Assert: updates employee with matching id

### Automated Test Plan

#### Integration/API Checks

* Test `DashboardServlet` with valid and invalid session attributes
* Test `EmployeeService` with valid and invalid employee data

#### Regression Suite

* Test `Employee` class with various input values
* Test `EmployeeService` class with various input values
* Test `DashboardServlet` with various input values

### Manual Test Cases

#### Top User Flows

1. **Login and View Dashboard**
	* Steps:
		1. Access `/login.jsp`
		2. Enter valid username and password
		3. Click login button
		4. Access `/dashboard`
	* Expected Result: View list of employees
2. **Add New Employee**
	* Steps:
		1. Access `/dashboard`
		2. Click add employee button
		3. Enter new employee data
		4. Click save button
	* Expected Result: New employee added to list
3. **Update Existing Employee**
	* Steps:
		1. Access `/dashboard`
		2. Click edit employee button
		3. Update employee data
		4. Click save button
	* Expected Result: Employee updated

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `jakarta.servlet` package changes
	+ `java.util.ArrayList` changes
	+ `java.io.IOException` changes
	+ `java.lang.String` changes
	+ `java.lang.Double` changes