# 🪜 SuccessLadder

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-6-25A162?logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-5-78A641)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen)

> A hands-on Spring Boot project for learning and practising **automation testing**: unit, integration and end-to-end, using **Java 25**, **Spring Boot 4**, **JUnit 6** and **Mockito**.

👨‍💻 **Author:** Asoh Yannick, Full Stack Java Developer (Spring Boot and Angular)
📧 **Email:** `keepcoding200@gmail.com`
🔗 **LinkedIn:** `https://www.linkedin.com/in/asohyannick`
🐙 **GitHub:** `https://github.com/asohyannick`

---

## 📚 Table of Contents

1. [Goals](#-goals)
2. [Tech Stack](#-tech-stack)
3. [Project Structure](#-project-structure)
4. [API Endpoints](#-api-endpoints)
5. [Testing Strategy](#-testing-strategy)
6. [Running the Tests](#-running-the-tests)
7. [Known Warnings](#-known-warnings)
8. [Contributing](#-contributing-and-collaboration)
9. [Roadmap](#-roadmap)
10. [Contact](#-contact)

---

## 🎯 Goals

- Learn how to write **fast, reliable and readable automated tests** in a modern Spring Boot application.
- Understand *when* to use each kind of test: unit, slice, integration and end-to-end.
- Build a friendly, open learning space where Java developers around the world can share testing ideas.

---

## 🧰 Tech Stack

| Area | Technology |
|---|---|
| ☕ Language | Java 25 |
| 🌱 Framework | Spring Boot 4.2.0 (Spring Framework 7) |
| 🧪 Test framework | JUnit 6 (Jupiter) |
| 🎭 Mocking | Mockito (via `@ExtendWith(MockitoExtension.class)` and `@MockitoBean`) |
| ✅ Assertions | JUnit Assertions and AssertJ |
| 🌐 Web layer testing | Spring `MockMvc` with `@WebMvcTest` |
| 🛠️ Build tool | Maven (Maven Wrapper included) |
| ✂️ Boilerplate | Lombok |

---

## 🗂️ Project Structure

```
successLadder
├── src
│   ├── main/java/com/successLadder/successLadder
│   │   ├── SuccessLadderApplication.java
│   │   └── repository
│   │       ├── controller/userController/UserController.java
│   │       ├── service/userService/UserService.java
│   │       └── userRepository/
│   │           ├── UserRepository.java
│   │           └── ImMemoryUserRepository.java
│   └── test/java/com/successLadder/successLadder
│       ├── SuccessLadderApplicationTests.java      # 🔗 Integration test
│       └── userServiceTest
│           ├── UserServiceTest.java                # 🧱 Unit tests (Mockito)
│           └── UserControllerTest.java             # 🌐 Web-layer slice tests
└── pom.xml
```

---

## 🔌 API Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/v1/users` | Returns all user names |
| `GET` | `/api/v1/users/search?prefix=j` | Returns names starting with the prefix (case-insensitive). Returns `400` if `prefix` is missing |

---

## 🧪 Testing Strategy

```
        ▲   End-to-End      (few, slowest)   🌍
       ╱ ╲  Integration     (some)           🔗
      ╱───╲ Slice / Web     (more)           🌐
     ╱─────╲ Unit           (many, fastest)  🧱
```

### 🧱 1. Unit tests: JUnit 6 and Mockito
Test **one class in isolation**. Collaborators are replaced with mocks, so tests run in milliseconds and need no Spring context.

- `UserServiceTest` mocks `UserRepository` with `@Mock` and injects it with `@InjectMocks`.
- Uses the **Arrange / Act / Assert** pattern.
- Covers happy paths, blank or null input, and parameterized cases (`@ParameterizedTest`, `@CsvSource`, `@NullAndEmptySource`).
- Verifies behaviour with `when(...).thenReturn(...)`, `thenThrow(...)` and `verifyNoInteractions(...)`.

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository userRepository;
    @InjectMocks UserService userService;

    @Test
    void searchUsers_returnsOnlyNamesStartingWithPrefix() {
        when(userRepository.findAll()).thenReturn(List.of("Peter", "James", "John"));

        List<String> result = userService.searchUsers("j");

        assertEquals(List.of("James", "John"), result);
    }
}
```

### 🌐 2. Web-layer (slice) tests: `@WebMvcTest`
Load **only the web layer** (controller, JSON, status codes). The service is replaced with `@MockitoBean`.

```java
@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired MockMvc mockMvc;
    @MockitoBean UserService userService;

    @Test
    void getUsers_returns200AndJsonArray() throws Exception {
        when(userService.getUsers()).thenReturn(List.of("Peter", "James"));

        mockMvc.perform(get("/api/v1/users"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0]").value("Peter"));
    }
}
```

### 🔗 3. Integration tests: `@SpringBootTest`
Boot the **full application context** and verify that all beans wire together correctly. `SuccessLadderApplicationTests.contextLoads()` catches problems such as missing or duplicate beans.

### 🌍 4. End-to-end tests (in progress)
Start the whole application on a random port with `@SpringBootTest(webEnvironment = RANDOM_PORT)` and call the real HTTP endpoints, checking the full flow from request to response. See the [Roadmap](#-roadmap).

---

## ▶️ Running the Tests

Prerequisites: **JDK 25** and an internet connection for the first Maven download.

```bash
# Linux / macOS
./mvnw clean test

# Windows (PowerShell)
./mvnw clean test
# or
.\mvnw.cmd clean test
```

Run a single test class:

```bash
./mvnw -Dtest=UserServiceTest test
```

In IntelliJ IDEA, click the green ▶ icon in the gutter next to a test class or method.

---

## ⚠️ Known Warnings

On JDK 24+ you may see messages about Mockito *self-attaching* and *dynamic agent loading*. They are harmless today. They can be removed by loading Mockito as a `-javaagent` through the Maven Surefire `argLine`. Contributions that document or improve this setup are welcome. 🙌

---

## 🤝 Contributing and Collaboration

🌍 **Java developers from all over the world are invited to join in.** Whether you are a student writing your first `@Test` or a senior engineer with strong opinions on test design, your ideas, questions and pull requests help everyone learn.

### 💡 Ways to contribute

- 🧪 Add new test examples (parameterized tests, `ArgumentCaptor`, `@Nested`, custom assertions)
- 🐛 Report bugs or flaky tests
- 📖 Improve documentation and explanations
- 🧱 Add new features that make good testing exercises
- 🔁 Review pull requests and share feedback
- 🌐 Translate the documentation

### 🚀 How to get started

1. 🍴 **Fork** this repository.
2. 📥 **Clone** your fork:
   ```bash
   git clone  https://github.com/asohyannick/successLadderJUnitMockitoAPI.git
   ```
3. 🌿 **Create a branch**:
   ```bash
   git checkout -b feature/add-argument-captor-tests
   ```
4. ✍️ Make your changes and **write tests** for them.
5. ✅ Make sure everything passes: `./mvnw clean test`
6. 💾 **Commit** with a clear message, for example `test: add ArgumentCaptor example for addUser`.
7. 📤 **Push** your branch and open a **Pull Request** describing what you changed and why.

### 📏 Testing guidelines

- Name tests as `method_condition_expectedResult`.
- Follow **Arrange / Act / Assert**.
- Test **one behaviour per test**.
- Prefer the **fastest** test type that proves the behaviour (unit before slice before integration).
- Cover the **unhappy paths** (null, empty, exceptions) as well as the happy ones.
- Do not over-use `verify`. Assert on results first.
- Keep tests independent. They must not rely on execution order.

### 💬 Discuss and collaborate

- 🗣️ Open a **GitHub Discussion** to share ideas or ask questions.
- 🏷️ Look for issues labelled `good first issue` and `help wanted`.
- 📧 Prefer email? Write to `your.email@example.com`.

### 🕊️ Code of conduct

Be respectful, patient and inclusive. We learn best together, and every question is a good question. 💙

---

## 🗺️ Roadmap

- [x] Unit tests with JUnit 6 and Mockito
- [x] Parameterized tests
- [x] Web-layer tests with `@WebMvcTest` and `@MockitoBean`
- [x] Context-load integration test
- [ ] `ArgumentCaptor` and advanced `verify` examples
- [ ] Global exception handling with `@RestControllerAdvice` (and tests)
- [ ] Persistence layer with a database and **Testcontainers**
- [ ] Full end-to-end tests with `@SpringBootTest(webEnvironment = RANDOM_PORT)`
- [ ] Code coverage reports with JaCoCo
- [ ] CI pipeline (GitHub Actions) running the tests on every pull request

---

## 📬 Contact

**Asoh Yannick**
Full Stack Java Developer (Spring Boot and Angular)

📧 `keepcoding200@gmail.com` · 🔗 LinkedIn · 🐙 GitHub

⭐ If this project helps you learn, please give it a star and share it with other developers!