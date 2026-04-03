const URL_AUTH = "http://localhost:8080/api/auth";

async function register(){

    const requestData  = {
        name : document.getElementById('signupName').value,
        email : document.getElementById('signupEmail').value,
        password : document.getElementById('signupPassword').value
    };

    const res = await fetch(`${URL_AUTH}/register`, {
        method : "POST",
        headers : {'Content-type' : 'application/json'},
        body : JSON.stringify(requestData)
    });

    const msg = await res.text();
    alert(msg);
}//register

async function login() {
    
    const loginData = {
        email : document.getElementById('loginEmail').value,
        password : document.getElementById('loginPassword').value
    };

    const res = await fetch(`${URL_AUTH}/login`, {
        method : "POST",
        headers : {'Content-type' : 'application/json'},
        body : JSON.stringify(loginData)
    });

    const msg = await res.text();
    alert(msg);

    //Redirect to dashboard.html page
    if(msg.includes("Login Successful")) {
        window.location.href = "dashboard.html";
    }
}//login