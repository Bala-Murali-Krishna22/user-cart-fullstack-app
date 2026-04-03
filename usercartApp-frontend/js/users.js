const BASE_URL = "http://localhost:8080/api/users";

let editId = null;

//load users
async function loadUsers() {
    const res = await fetch(`${BASE_URL}`);
    const users = await res.json();

    let rows = "";

    users.forEach(u => {
        rows += `
        <tr>
            <td>${u.id}</td>
            <td>${u.name}</td>
            <td>${u.email}</td>
            <td>${u.password}</td>
            <td>
                <button class="btn btn-warning btn-sm" onclick="editUser(${u.id}, '${u.name}', '${u.email}')">Edit</button>
                <button class="btn btn-danger btn-sm" onclick="deleteUser(${u.id})">Delete</button>
            </td>
        </tr>
        `;
    });

    document.getElementById("usersTable").innerHTML = rows;
}

//add, update
async function addUser() {

    const dto = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value
    };

    if (editId) {
        //update
        await fetch(`${BASE_URL}/${editId}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(dto)
        });

        editId = null;

    } else {
        //add
        await fetch(`${BASE_URL}`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(dto)
        });
    }

    loadUsers();

    //Clear form
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("password").value = "";
}

//edit
function editUser(id, name, email) {
    editId = id;

    document.getElementById("name").value = name;
    document.getElementById("email").value = email;
}

//delete
async function deleteUser(id) {
    await fetch(`${BASE_URL}/${id}`, {
        method: "DELETE"
    });

    loadUsers();
}