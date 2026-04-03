const PROD_URL = "http://localhost:8080/api";

//load data
async function loadProducts() {

    const search = document.getElementById("search").value;
    const category = document.getElementById("category").value;

    let url = `${PROD_URL}/products`;

    const params = new URLSearchParams();

    if (search) {
        params.append("search", search);
    }

    if (category) {
        params.append("category", category);
    }

    if (params.toString()) {
        url += "?" + params.toString();
    }

    console.log("Function called");

    const res = await fetch(url);
    const products = await res.json();

    let rows = "";

    products.forEach(p => {
        rows += `
        <tr>
            <td>${p.id}</td>
            <td>${p.name}</td>
            <td>${p.category}</td>
            <td>${p.price}</td>
        </tr>
        `;
    });

    document.getElementById("productsTable").innerHTML = rows;
}

loadProducts();