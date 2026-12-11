

\# CodeCraftHub



CodeCraftHub is a RESTful Spring Boot application that helps users manage their personal learning courses. It allows users to create, retrieve, update, and delete courses while tracking their target completion dates and progress.



\## Features



\- Create new learning courses.

\- Retrieve all courses or a specific course by ID.

\- Update existing courses.

\- Delete courses.

\- Track course completion status.

\- Automatically generate course IDs and creation timestamps.

\- Validate required fields and allowed course statuses.

\- Store course information in a JSON file (`courses.json`).

\- Automatically create the JSON file if it does not exist.

\- View course statistics by status.



\## Technologies Used



\- Java 21

\- Spring Boot 3.5.7

\- Apache Maven

\- Jackson

\- REST API

\- JSON file storage



\## Prerequisites



Before running the application, make sure you have installed:



\- Java Development Kit (JDK) 21 or later.

\- Apache Maven 3.9 or later.



Check your installations:



```bash

java -version

mvn -version

```



\## Installation and Setup



1\. Open a terminal or Command Prompt.

2\. Navigate to the project directory:



```bash

cd codecrafthub

```



3\. Build the project:



```bash

mvn clean install

```



4\. Start the Spring Boot application:



```bash

mvn spring-boot:run

```



The application runs at:



```text

http://localhost:8080

```



\## Data Storage



Course information is stored in a file named `courses.json` in the project working directory.



The file is automatically created when it does not exist.



Each course contains:



\- `id`: Automatically generated unique identifier.

\- `name`: Course name.

\- `description`: Course description.

\- `target\_date`: Target completion date in YYYY-MM-DD format.

\- `status`: Course progress status.

\- `created\_at`: Automatically generated creation timestamp.



Allowed course statuses:



\- Not Started

\- In Progress

\- Completed



\## API Endpoints



Base URL:



```text

http://localhost:8080/api/courses

```



| Method | Endpoint | Description |

|---|---|---|

| POST | `/api/courses` | Create a course |

| GET | `/api/courses` | Retrieve all courses |

| GET | `/api/courses/{id}` | Retrieve a course by ID |

| PUT | `/api/courses/{id}` | Update a course |

| DELETE | `/api/courses/{id}` | Delete a course |

| GET | `/api/courses/stats` | Retrieve course statistics |



\## API Examples



\### 1. Create a Course



Request:



```http

POST /api/courses

Content-Type: application/json

```



JSON body:



```json

{

&#x20; "name": "Python Basics",

&#x20; "description": "Learn Python programming fundamentals",

&#x20; "target\_date": "2027-02-01",

&#x20; "status": "Not Started"

}

```



The application automatically generates the course ID and creation timestamp.



\### 2. Retrieve All Courses



```http

GET /api/courses

```



\### 3. Retrieve a Course by ID



```http

GET /api/courses/1

```



\### 4. Update a Course



```http

PUT /api/courses/1

Content-Type: application/json

```



JSON body:



```json

{

&#x20; "name": "Advanced Python",

&#x20; "description": "Learn advanced Python programming",

&#x20; "target\_date": "2027-03-01",

&#x20; "status": "In Progress"

}

```



\### 5. Delete a Course



```http

DELETE /api/courses/1

```



\### 6. Retrieve Course Statistics



```http

GET /api/courses/stats

```



Example response:



```json

{

&#x20; "totalCourses": 3,

&#x20; "coursesByStatus": {

&#x20;   "Not Started": 1,

&#x20;   "In Progress": 1,

&#x20;   "Completed": 1

&#x20; }

}

```



\## Error Handling



The API provides appropriate HTTP status codes:



| Status Code | Meaning |

|---|---|

| 200 | Request successful |

| 201 | Course created successfully |

| 204 | Course deleted successfully |

| 400 | Invalid input or missing required fields |

| 404 | Course not found |

| 500 | Internal server or file operation error |



Validation includes:



\- Course name is required.

\- Course description is required.

\- Target date is required.

\- Status must be one of the three allowed values.



\## Troubleshooting



\### Port 8080 is already in use



Stop the other application using port 8080 or change the port in `application.properties`.



\### Maven is not recognized



Make sure Maven is installed and its `bin` directory is added to the Windows PATH.



\### Java version problems



Check your Java version:



```bash

java -version

```



Make sure Java 21 or later is installed.



\### JSON file problems



Check that `courses.json` contains valid JSON and that the application has permission to read and write the file.



\### Invalid date format



Use the following format for `target\_date`:



```text

YYYY-MM-DD

```



\## Project Structure



```text

codecrafthub/

├── src/

│   └── main/

│       ├── java/

│       │   └── com/

│       │       └── codecrafthub/

│       │           ├── controller/

│       │           │   └── CourseController.java

│       │           ├── model/

│       │           │   └── Course.java

│       │           ├── service/

│       │           │   └── CourseService.java

│       │           └── CodeCraftHubApplication.java

│       └── resources/

│           └── application.properties

├── courses.json

├── pom.xml

└── README.md

```



\## License



This project was developed as a learning project for practicing Java, Spring Boot, REST APIs, and JSON-based data persistence.



