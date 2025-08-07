# 🧑‍💼 Job Portal Web Application

A simple **Job Posting Web App** built using **Spring Boot + JSP + JSTL** that allows users to add and view job listings.

## 🚀 Features

- 📝 Add a new job post (Profile, Description, Experience, Tech Stack)
- 📋 View all posted jobs
- 🎨 Clean Bootstrap-based UI
- 🔁 In-memory data store using a Java list (no database required)

## 🛠️ Tech Stack

- Java 17+
- Spring Boot 3+
- JSP + JSTL
- Spring MVC
- Bootstrap 5

## 📁 Project Structure

```
JobPortal/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.jonnes.JobApp/
│   │   │       ├── JobController.java
│   │   │       ├── JobService.java
│   │   │       ├── JobRepo.java
│   │   │       └── JobPost.java
│   │   └── resources/
│   │       └── application.properties
│   └── webapp/
│       └── WEB-INF/
│           └── views/
│               ├── home.jsp
│               ├── addjob.jsp
│               ├── success.jsp
│               └── viewalljobs.jsp
├── pom.xml
└── README.md
```

## 🔧 How It Works

### ➕ Add Job Flow

1. User fills the job form at `/addjob.jsp`
2. Form is submitted to `/handleForm`
3. `JobController` receives `JobPost` object
4. Calls `JobService.addjob(job)`
5. Adds job to list in `JobRepo`
6. Redirects to `success.jsp`

### 📋 View All Jobs Flow

1. User visits `/viewalljobs`
2. `JobController` calls `JobService.getAlljobs()`
3. Adds result to model:
```java
model.addAttribute("jobs", jobPosts);
```
4. JSP reads it:
```jsp
<c:forEach var="jobPost" items="${jobs}">
```

## ▶️ How to Run

### Prerequisites

- Java 17+
- Maven
- IDE (IntelliJ / Eclipse)

### Steps

1. Clone the project:
```bash
git clone https://github.com/jonnes14/job-portal.git
cd job-portal
```

2. Run it:
```bash
mvn spring-boot:run
```

3. Open in browser:
```
http://localhost:8080/home
```

## 📄 Example Code Snippets

### ✅ Controller

```java
@GetMapping("/viewalljobs")
public String viewAllJobs(Model model) {
    List<JobPost> jobPosts = service.getAlljobs();
    model.addAttribute("jobs", jobPosts);
    return "viewalljobs";
}
```

### ✅ viewalljobs.jsp

```jsp
<c:forEach var="jobPost" items="${jobs}">
    <div class="card">
        <h5>${jobPost.postProfile}</h5>
        <p>${jobPost.postDesc}</p>
        <p>${jobPost.reqExperience} years</p>
        <ul>
            <c:forEach var="tech" items="${jobPost.postTechStack}">
                <li>${tech}</li>
            </c:forEach>
        </ul>
    </div>
</c:forEach>
```

## 🙋‍♂️ Author

Made with ❤️ by **Jonnes Vasanth**  
🔗 [GitHub](https://github.com/jonnes14)

## 🧠 Learnings

- Spring MVC flow
- JSP & JSTL with Spring Boot
- Using Model to pass data to JSP
- Building Java web apps without a DB

## 📃 License

Open-source and free to use for learning and practice.
