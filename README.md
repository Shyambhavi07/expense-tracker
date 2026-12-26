\# Expense Tracker API



REST API to manage daily expenses.



\## Tech Stack

Java 25, Spring Boot 4, Spring Data JPA, Oracle Database, Maven



\## Features

\- Add, view, update and delete expenses

\- Input validation



\## API

| Method | URL | Action |

|---|---|---|

| GET | /expenses | View all |

| POST | /expenses | Add |

| PUT | /expenses/{id} | Update |

| DELETE | /expenses/{id} | Delete |



\## Run Locally

1\. Create an Oracle user for the app.

2\. Create `secret.properties` in the project root:

&#x20;  `spring.datasource.password=your\_password`

3\. Run `ExpenseTrackerApplication`.



\## Planned

Login, React frontend, AI expense categories

