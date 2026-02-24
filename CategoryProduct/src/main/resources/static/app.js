const API_URL = "http://localhost:8080/categories";

// Load categories when page opens
window.onload = function () {
    loadCategories();
};

// GET all categories
function loadCategories() {
    fetch(API_URL)
        .then(response => response.json())
        .then(data => {
            const list = document.getElementById("categoryList");
            list.innerHTML = "";

            data.forEach(cat => {
                const li = document.createElement("li");
                li.textContent = cat.name;
                list.appendChild(li);
            });
        });
}


function addCategory() {
    const name = document.getElementById("name").value;

    fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ name: name })
    })
    .then(() => {
        document.getElementById("name").value = "";
        loadCategories();
    });
}