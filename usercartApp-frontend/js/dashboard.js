window.onload = function () {
    showUsers();
};

function showUsers() {
    document.getElementById("usersSection").style.display = "block";
    document.getElementById("productsSection").style.display = "none";

    if (typeof loadUsers === "function") {
        loadUsers();
    }
}

function showProducts() {
    document.getElementById("usersSection").style.display = "none";
    document.getElementById("productsSection").style.display = "block";

    if (typeof loadProducts === "function") {
        loadProducts();
    }
}