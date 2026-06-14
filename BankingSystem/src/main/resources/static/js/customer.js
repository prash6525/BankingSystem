function createCustomer() {

    const customer = {

        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        mobile: document.getElementById("mobile").value
    };

    fetch("/customers", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(customer)

    })
    .then(response => response.json())
    .then(data => {
        alert("Customer Created");
        loadCustomers();
    });
}

function loadCustomers() {

    fetch("/customers")

    .then(response => response.json())

    .then(customers => {

        let rows = "";

        customers.forEach(customer => {

            rows += `
                <tr>
                    <td>${customer.customerId}</td>
                    <td>${customer.name}</td>
                    <td>${customer.email}</td>
                    <td>${customer.mobile}</td>
                </tr>
            `;
        });

        document.getElementById(
            "customerTable").innerHTML = rows;
    });
}