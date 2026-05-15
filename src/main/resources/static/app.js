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

    if (editingEntryId === entryId) {
        resetEntryForm();
    }

    await Promise.all([loadEntries(userName), loadDashboard()]);
    setStatus("Entry deleted.");
}

function triggerFilteredLoad() {
    clearTimeout(debounceId);
    debounceId = setTimeout(() => {
        loadEntries().catch((error) => setStatus(error.message));
    }, 250);
}

userForm.addEventListener("submit", (event) => {
    createUser(event).catch((error) => setStatus(error.message));
});

entryForm.addEventListener("submit", (event) => {
    saveEntry(event).catch((error) => setStatus(error.message));
});

userSelect.addEventListener("change", () => {
    resetEntryForm();
    loadEntries().catch((error) => setStatus(error.message));
});

refreshButton.addEventListener("click", () => {
    Promise.all([loadEntries(), loadDashboard()]).catch((error) => setStatus(error.message));
});

cancelEditButton.addEventListener("click", () => {
    resetEntryForm();
    setStatus("Edit cancelled.");
});

[searchKeywordNode, filterCategoryNode, filterSentimentNode, filterFavouriteNode].forEach((node) => {
    const eventName = node.tagName === "INPUT" && node.type === "text" ? "input" : "change";
    node.addEventListener(eventName, triggerFilteredLoad);
});

Promise.all([loadUsers(), loadDashboard()]).catch((error) => {
    setStatus(`${error.message}. Ensure MongoDB is running and the API is available on port 8081.`);
});
