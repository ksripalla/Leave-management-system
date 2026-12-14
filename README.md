# Leave Management System

A simple leave management app I built with Spring Boot to practice how real backend projects are put together. Employees can apply for leave, and their manager can approve or reject it. The app keeps track of how many leave days each person has left.

## What it can do

- Add employees and assign each one a manager
- Create leave types like Casual, Sick and Earned
- Give each employee a yearly leave balance
- Apply for leave, and the number of days is counted automatically
- Block the request if the dates are wrong or there aren't enough days left
- Let a manager see the pending requests from their team
- Approve or reject a request (only the employee's own manager can do this)
- Reduce the balance only when a request is approved

## Built with

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman (for testing the APIs)

## How the code is organized

I followed a layered structure:

- `dto`: the entity classes that become database tables
- `repository`: interfaces that extend JpaRepository
- `dao`: connects the repositories to the services
- `service`: the business rules
- `controller`: the REST APIs
- `exception`: custom errors and a global exception handler

## Database tables

- **employee**: name, email, password, role, manager (an employee's manager is also an employee)
- **leave_type**: name, max days per year
- **leave_balance**: employee, leave type, year, total days, used days
- **leave_request**: employee, leave type, from and to dates, number of days, reason, status, approved by, manager comment

## How to run it

1. Install Java (17 or higher) and MySQL.
2. Create an empty database named `leave_management_db`.
3. Open `src/main/resources/application.properties` and put in your own MySQL username and password.
4. Run the project from your IDE, or with `mvn spring-boot:run`.
5. The app starts on `http://localhost:8080` and creates the tables by itself.

## APIs

Base URL: `http://localhost:8080`

### Employees

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/employees` | Add an employee |
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get one employee |
| GET | `/employees/manager/{managerId}` | Get all employees under a manager |

Optional param for POST: `managerId`

Sample body:
```json
{
  "name": "Kavya",
  "email": "kavya@mail.com",
  "password": "1234",
  "role": "EMPLOYEE"
}
```

### Leave Types

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/leave-types` | Add a leave type |
| GET | `/leave-types` | Get all leave types |
| GET | `/leave-types/{id}` | Get one leave type |

Sample body:
```json
{
  "name": "Casual",
  "maxDaysPerYear": 12
}
```

### Leave Balances

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/leave-balances` | Create a balance for an employee |
| GET | `/leave-balances/employee/{employeeId}` | See an employee's balances |

Params for POST: `employeeId`, `leaveTypeId`, `year`

### Leave Requests

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/leave-requests/apply` | Apply for leave |
| GET | `/leave-requests/employee/{employeeId}` | See an employee's requests |
| GET | `/leave-requests/pending/manager/{managerId}` | See pending requests for a manager |
| PUT | `/leave-requests/{requestId}/approve` | Approve a request |
| PUT | `/leave-requests/{requestId}/reject` | Reject a request |

Params for apply: `employeeId`, `leaveTypeId`, `fromDate`, `toDate`, `reason`
Params for approve and reject: `managerId`, `comment` (optional)

Example:
```
POST /leave-requests/apply?employeeId=2&leaveTypeId=1&fromDate=2026-12-20&toDate=2026-12-22&reason=Family function
```

### Error responses

| Status | When |
|--------|------|
| 404 | Employee, leave type or request not found |
| 400 | Not enough balance, wrong dates, request already handled, or the wrong manager |

## Try it in Postman

1. Add a manager, then an employee under that manager
2. Add a leave type
3. Create a leave balance for the employee
4. Apply for leave as the employee
5. Approve it as the manager
6. Check the balance again. The used days go up

Some errors you can try on purpose: asking for more days than are left, a From date after the To date, approving the same request twice, or approving as someone who isn't the manager.

## What I want to add next

- Login and password hashing with Spring Security
- Hiding the password field in API responses
- A simple front end

## About me

I'm Kavya, a fresher focusing on Java development. This is one of my practice projects while I learn Spring Boot.
