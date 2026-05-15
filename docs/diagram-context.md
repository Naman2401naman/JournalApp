# Diagram context bundle

Generated: 2026-05-13T14:16:40.9868828+05:30

## Project metadata

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\pom.xml" (head)

```
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>2.7.18</version>
		<relativePath/> <!-- lookup parent from repository -->
	</parent>
	<groupId>com.example</groupId>
	<artifactId>journalApp</artifactId>
	<version>0.0.1-SNAPSHOT</version>
	<name/>
	<description/>
	<url/>
	<licenses>
		<license/>
	</licenses>
	<developers>
		<developer/>
	</developers>
	<scm>
		<connection/>
		<developerConnection/>
		<tag/>
		<url/>
	</scm>
	<properties>
		<java.version>11</java.version>
	</properties>
	<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-mongodb</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-security</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-validation</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-web</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-actuator</artifactId>
		</dependency>

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-devtools</artifactId>
			<scope>runtime</scope>
			<optional>true</optional>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.security</groupId>
			<artifactId>spring-security-test</artifactId>
			<scope>test</scope>
		</dependency>
	</dependencies>

	<build>
		<plugins>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
			</plugin>
		</plugins>
	</build>

</project>
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\resources\application.properties" (head)

```
spring.application.name=journalApp
server.port=8081
spring.data.mongodb.uri=${MONGODB_URI:mongodb://localhost:27017/journaldb}
spring.data.mongodb.auto-index-creation=true
management.endpoints.web.exposure.include=health,info
management.endpoint.health.show-details=always
info.app.name=Journal Project
info.app.description=Final-year style journal management project built with Spring Boot and MongoDB
info.app.version=1.0.0
```

## Source inventory

### Java sources

```text
src\main\java\com\example\journalApp\config\SecurityConfig.java
src\main\java\com\example\journalApp\controller\ApiExceptionHandler.java
src\main\java\com\example\journalApp\controller\DashboardController.java
src\main\java\com\example\journalApp\controller\JournalEntryController.java
src\main\java\com\example\journalApp\controller\UserController.java
src\main\java\com\example\journalApp\dto\CreateUserRequest.java
src\main\java\com\example\journalApp\dto\DashboardSummaryResponse.java
src\main\java\com\example\journalApp\dto\JournalEntryRequest.java
src\main\java\com\example\journalApp\dto\JournalEntryResponse.java
src\main\java\com\example\journalApp\dto\UserResponse.java
src\main\java\com\example\journalApp\entity\EntryCategory.java
src\main\java\com\example\journalApp\entity\EntrySentiment.java
src\main\java\com\example\journalApp\entity\JournalEntry.java
src\main\java\com\example\journalApp\entity\User.java
src\main\java\com\example\journalApp\JournalAppApplication.java
src\main\java\com\example\journalApp\repository\JournalEntryRepository.java
src\main\java\com\example\journalApp\repository\UserRepository.java
src\main\java\com\example\journalApp\service\DashboardService.java
src\main\java\com\example\journalApp\service\JournalEntryService.java
src\main\java\com\example\journalApp\service\UserService.java
```

### Frontend sources

```text
src\main\resources\static\app.js
src\main\resources\static\index.html
src\main\resources\static\styles.css
```

## Key files (head)

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\config\SecurityConfig.java" (head)

```
package com.example.journalApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeRequests(auth -> auth.anyRequest().permitAll())
                .httpBasic().disable()
                .formLogin().disable()
                .build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
                User.withUsername("admin")
                        .password("{noop}admin123")
                        .roles("ADMIN")
                        .build()
        );
    }
}
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\controller\ApiExceptionHandler.java" (head)

```
package com.example.journalApp.controller;

import com.mongodb.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(Map.of("message", exception.getMessage()));
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateKey(DuplicateKeyException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Username already exists."));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError error : exception.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(Map.of(
                "message", "Validation failed.",
                "errors", errors
        ));
    }
}
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\resources\static\app.js" (head)

```
const userForm = document.getElementById("user-form");
const entryForm = document.getElementById("entry-form");
const userSelect = document.getElementById("user-select");
const statusNode = document.getElementById("status");
const entriesNode = document.getElementById("entries");
const refreshButton = document.getElementById("refresh-button");
const cancelEditButton = document.getElementById("cancel-edit-button");
const saveEntryButton = document.getElementById("save-entry-button");
const totalUsersNode = document.getElementById("total-users");
const totalEntriesNode = document.getElementById("total-entries");
const todayEntriesNode = document.getElementById("today-entries");
const activeUserNode = document.getElementById("active-user");
const categoryBreakdownNode = document.getElementById("category-breakdown");
const sentimentBreakdownNode = document.getElementById("sentiment-breakdown");
const searchKeywordNode = document.getElementById("search-keyword");
const filterCategoryNode = document.getElementById("filter-category");
const filterSentimentNode = document.getElementById("filter-sentiment");
const filterFavouriteNode = document.getElementById("filter-favourite");

let editingEntryId = null;
let debounceId = null;

async function api(url, options = {}) {
    const response = await fetch(url, {
        headers: {
            "Content-Type": "application/json",
            ...(options.headers || {})
        },
        ...options
    });

    if (!response.ok) {
        const errorBody = await response.json().catch(() => ({}));
        const message = errorBody.message || "Request failed";
        if (errorBody.errors) {
            const details = Object.values(errorBody.errors).join(" ");
            throw new Error(`${message} ${details}`.trim());
        }
        throw new Error(message);
    }

    if (response.status === 204) {
        return null;
    }

    return response.json();
}

function setStatus(message) {
    statusNode.textContent = message;
}

function currentUserName() {
    return userSelect.value;
}

function resetEntryForm() {
    entryForm.reset();
    editingEntryId = null;
    saveEntryButton.textContent = "Save Entry";
    cancelEditButton.classList.add("hidden");
}

function formatDate(value) {
    return value ? new Date(value).toLocaleString() : "No timestamp";
}

function escapeHtml(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll("\"", "&quot;")
        .replaceAll("'", "&#39;");
}

function renderBreakdown(node, values, altClass = "") {
    const items = Object.entries(values || {});
    node.innerHTML = items.length
        ? items.map(([key, count]) => `<span class="chip ${altClass}">${escapeHtml(key)}: ${count}</span>`).join("")
        : "<span class=\"chip\">No data</span>";
}

function renderDashboard(summary) {
    totalUsersNode.textContent = summary.totalUsers;
    totalEntriesNode.textContent = summary.totalEntries;
    todayEntriesNode.textContent = summary.todayEntries;
    activeUserNode.textContent = summary.mostActiveUser || "N/A";
    renderBreakdown(categoryBreakdownNode, summary.categoryBreakdown);
    renderBreakdown(sentimentBreakdownNode, summary.sentimentBreakdown, "tag-alt");
}

function renderEntries(entries) {
    if (!entries.length) {
        entriesNode.innerHTML = "<article class=\"entry-card\"><p class=\"entry-content\">No entries match the current filters.</p></article>";
        return;
    }

    entriesNode.innerHTML = entries.map((entry) => `
        <article class="entry-card">
            <div class="entry-head">
                <div>
                    <h3>${escapeHtml(entry.title)}</h3>
                    <p class="entry-meta">Created: ${formatDate(entry.createdAt)} | Updated: ${formatDate(entry.updatedAt)}</p>
                </div>
                <div class="entry-tags">
                    <span class="chip">${escapeHtml(entry.category)}</span>
                    <span class="chip tag-alt">${escapeHtml(entry.sentiment)}</span>
                    ${entry.favourite ? "<span class=\"chip\">Favourite</span>" : ""}
                </div>
            </div>
            <p class="entry-content">${escapeHtml(entry.content)}</p>
            <div class="entry-actions">
                <button type="button" class="ghost" data-edit="${entry.id}">Edit</button>
                <button type="button" data-delete="${entry.id}">Delete</button>
            </div>
        </article>
    `).join("");

    document.querySelectorAll("[data-edit]").forEach((button) => {
        button.addEventListener("click", () => startEditing(button.dataset.edit, entries));
    });

    document.querySelectorAll("[data-delete]").forEach((button) => {
        button.addEventListener("click", () => deleteEntry(button.dataset.delete));
    });
}

function startEditing(entryId, entries) {
    const entry = entries.find((item) => item.id === entryId);
    if (!entry) {
        return;
    }

    editingEntryId = entry.id;
    document.getElementById("title").value = entry.title;
    document.getElementById("content").value = entry.content;
    document.getElementById("sentiment").value = entry.sentiment;
    document.getElementById("category").value = entry.category;
    document.getElementById("favourite").checked = entry.favourite;
    saveEntryButton.textContent = "Update Entry";
    cancelEditButton.classList.remove("hidden");
    setStatus(`Editing "${entry.title}".`);
}

function getEntryQueryString(userName) {
    const params = new URLSearchParams({ userName });

    if (searchKeywordNode.value.trim()) {
        params.set("keyword", searchKeywordNode.value.trim());
    }
    if (filterCategoryNode.value) {
        params.set("category", filterCategoryNode.value);
    }
    if (filterSentimentNode.value) {
        params.set("sentiment", filterSentimentNode.value);
    }
    if (filterFavouriteNode.checked) {
        params.set("favouriteOnly", "true");
    }

    return params.toString();
}

async function loadDashboard() {
    const summary = await api("/api/dashboard/summary");
    renderDashboard(summary);
}

async function loadUsers() {
    const previousSelection = currentUserName();
    const users = await api("/api/users");

    userSelect.innerHTML = users.length
        ? users.map((user) => `<option value="${escapeHtml(user.userName)}">${escapeHtml(user.userName)}</option>`).join("")
        : "<option value=\"\">No users</option>";

    if (!users.length) {
        entriesNode.innerHTML = "";
        setStatus("Create a user to begin working with the project.");
        return;
    }

    const nextUser = users.some((user) => user.userName === previousSelection) ? previousSelection : users[0].userName;
    userSelect.value = nextUser;
    await loadEntries(nextUser);
}

async function loadEntries(userName = currentUserName()) {
    if (!userName) {
        entriesNode.innerHTML = "";
        setStatus("Create a user to begin working with the project.");
        return;
    }

    const entries = await api(`/api/journal?${getEntryQueryString(userName)}`);
    renderEntries(entries);
    setStatus(`Loaded ${entries.length} filtered entr${entries.length === 1 ? "y" : "ies"} for ${userName}.`);
}

async function createUser(event) {
    event.preventDefault();

    const payload = {
        userName: document.getElementById("userName").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        sentimentAnalysis: document.getElementById("sentimentAnalysis").checked
    };

    const created = await api("/api/users", {
        method: "POST",
        body: JSON.stringify(payload)
    });

    userForm.reset();
    await loadUsers();
    userSelect.value = created.userName;
    await Promise.all([loadEntries(created.userName), loadDashboard()]);
    setStatus(`User ${created.userName} registered successfully.`);
}

async function saveEntry(event) {
    event.preventDefault();

    const userName = currentUserName();
    if (!userName) {
        setStatus("Create a user first.");
        return;
    }

    const payload = {
        title: document.getElementById("title").value,
        content: document.getElementById("content").value,
        sentiment: document.getElementById("sentiment").value,
        category: document.getElementById("category").value,
        favourite: document.getElementById("favourite").checked
    };

    const url = editingEntryId
        ? `/api/journal/${editingEntryId}?userName=${encodeURIComponent(userName)}`
        : `/api/journal?userName=${encodeURIComponent(userName)}`;
    const method = editingEntryId ? "PUT" : "POST";

    await api(url, {
        method,
        body: JSON.stringify(payload)
    });

    resetEntryForm();
    await Promise.all([loadEntries(userName), loadDashboard()]);
    setStatus(`Entry ${method === "POST" ? "saved" : "updated"} for ${userName}.`);
}

async function deleteEntry(entryId) {
    const userName = currentUserName();
    await api(`/api/journal/${entryId}?userName=${encodeURIComponent(userName)}`, {
        method: "DELETE"
    });

```

## Controllers and endpoint annotations

### Endpoints in "src\main\java\com\example\journalApp\controller\DashboardController.java"

```text
@RequestMapping("/api/dashboard")
@GetMapping("/summary")
```

### Endpoints in "src\main\java\com\example\journalApp\controller\JournalEntryController.java"

```text
@RequestMapping("/api/journal")
@PutMapping("/{entryId}")
@DeleteMapping("/{entryId}")
```

### Endpoints in "src\main\java\com\example\journalApp\controller\UserController.java"

```text
@RequestMapping("/api/users")
```

## Entities and DTOs (head)

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\entity\User.java" (head)

```
package com.example.journalApp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    private String userName;

    private String email;
    private boolean sentimentAnalysis;
    private String password;
    private LocalDateTime createdAt;

    @DBRef
    private List<JournalEntry> journalEntries = new ArrayList<>();

    private List<String> roles = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isSentimentAnalysis() {
        return sentimentAnalysis;
    }

    public void setSentimentAnalysis(boolean sentimentAnalysis) {
        this.sentimentAnalysis = sentimentAnalysis;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<JournalEntry> getJournalEntries() {
        return journalEntries;
    }

    public void setJournalEntries(List<JournalEntry> journalEntries) {
        this.journalEntries = journalEntries;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\entity\JournalEntry.java" (head)

```
package com.example.journalApp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "journal_entries")
public class JournalEntry {

    @Id
    private String id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private EntrySentiment sentiment;
    private EntryCategory category;
    private boolean favourite;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public EntrySentiment getSentiment() {
        return sentiment;
    }

    public void setSentiment(EntrySentiment sentiment) {
        this.sentiment = sentiment;
    }

    public EntryCategory getCategory() {
        return category;
    }

    public void setCategory(EntryCategory category) {
        this.category = category;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public void setFavourite(boolean favourite) {
        this.favourite = favourite;
    }
}
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\dto\CreateUserRequest.java" (head)

```
package com.example.journalApp.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class CreateUserRequest {

    @NotBlank(message = "Username is required.")
    @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters.")
    private String userName;

    @Email(message = "Email must be valid.")
    private String email;

    @NotBlank(message = "Password is required.")
    @Size(min = 6, max = 40, message = "Password must be between 6 and 40 characters.")
    private String password;

    private boolean sentimentAnalysis;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isSentimentAnalysis() {
        return sentimentAnalysis;
    }

    public void setSentimentAnalysis(boolean sentimentAnalysis) {
        this.sentimentAnalysis = sentimentAnalysis;
    }
}
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\dto\JournalEntryRequest.java" (head)

```
package com.example.journalApp.dto;

import com.example.journalApp.entity.EntryCategory;
import com.example.journalApp.entity.EntrySentiment;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class JournalEntryRequest {

    @NotBlank(message = "Title is required.")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters.")
    private String title;

    @NotBlank(message = "Content is required.")
    @Size(min = 10, max = 5000, message = "Content must be between 10 and 5000 characters.")
    private String content;

    @NotNull(message = "Sentiment is required.")
    private EntrySentiment sentiment;

    @NotNull(message = "Category is required.")
    private EntryCategory category;

    private boolean favourite;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public EntrySentiment getSentiment() {
        return sentiment;
    }

    public void setSentiment(EntrySentiment sentiment) {
        this.sentiment = sentiment;
    }

    public EntryCategory getCategory() {
        return category;
    }

    public void setCategory(EntryCategory category) {
        this.category = category;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public void setFavourite(boolean favourite) {
        this.favourite = favourite;
    }
}
```

### "C:\Users\naman\Downloads\journalApp (2)\journalApp\src\main\java\com\example\journalApp\dto\DashboardSummaryResponse.java" (head)

```
package com.example.journalApp.dto;

import java.util.Map;

public class DashboardSummaryResponse {

    private final long totalUsers;
    private final long totalEntries;
    private final long todayEntries;
    private final String mostActiveUser;
    private final Map<String, Long> categoryBreakdown;
    private final Map<String, Long> sentimentBreakdown;

    public DashboardSummaryResponse(
            long totalUsers,
            long totalEntries,
            long todayEntries,
            String mostActiveUser,
            Map<String, Long> categoryBreakdown,
            Map<String, Long> sentimentBreakdown
    ) {
        this.totalUsers = totalUsers;
        this.totalEntries = totalEntries;
        this.todayEntries = todayEntries;
        this.mostActiveUser = mostActiveUser;
        this.categoryBreakdown = categoryBreakdown;
        this.sentimentBreakdown = sentimentBreakdown;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public long getTotalEntries() {
        return totalEntries;
    }

    public long getTodayEntries() {
        return todayEntries;
    }

    public String getMostActiveUser() {
        return mostActiveUser;
    }

    public Map<String, Long> getCategoryBreakdown() {
        return categoryBreakdown;
    }

    public Map<String, Long> getSentimentBreakdown() {
        return sentimentBreakdown;
    }
}
```

