const api = "/api/books";

// Load all books
function loadBooks() {
    fetch(api)
        .then(res => res.json())
        .then(data => displayBooks(data))
        .catch(() => {
            document.getElementById("bookList").innerHTML = "<li>Error loading books.</li>";
        });
}

// Display books
function displayBooks(books) {
    const list = document.getElementById('bookList');
    if (!list) return;
    list.innerHTML = '';
    if (!books || books.length === 0) {
        list.innerHTML = '<li>No books available.</li>';
        return;
    }

    books.forEach(book => {
        const li = document.createElement('li');
        li.innerHTML = `<span><strong>${book.title}</strong> by ${book.author}</span>
                        <button onclick="deleteBook('${book.title}')">Delete</button>`;
        list.appendChild(li);
    });
}

// Add a book
function addBook() {
    const title = document.getElementById('title')?.value.trim();
    const author = document.getElementById('author')?.value.trim();
    if (!title || !author) {
        alert("Please enter both a title and an author.");
        return;
    }

    fetch(api, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ title, author })
    }).then(() => {
        document.getElementById('title').value = '';
        document.getElementById('author').value = '';
        loadBooks();
    });
}

// Delete a book
function deleteBook(title) {
    if (!confirm(`Are you sure you want to delete "${title}"?`)) return;
    fetch(`${api}/${encodeURIComponent(title)}`, { method: 'DELETE' })
        .then(() => loadBooks());
}

// Search book
function searchBook() {
    const title = document.getElementById('searchTitle')?.value.trim();
    if (!title) {
        loadBooks();
        return;
    }

    fetch(`${api}/search/${encodeURIComponent(title)}`)
        .then(res => res.json())
        .then(book => {
            const list = document.getElementById('bookList');
            if (!list) return;
            list.innerHTML = '';
            if (book.title) {
                const li = document.createElement('li');
                li.innerHTML = `<span><strong>${book.title}</strong> by ${book.author}</span>
                                <button onclick="deleteBook('${book.title}')">Delete</button>`;
                list.appendChild(li);
            } else {
                list.innerHTML = '<li>No book found.</li>';
            }
        });
}

// Auto-load books on pages with bookList
window.onload = loadBooks;