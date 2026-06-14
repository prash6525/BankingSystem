function createAccount() {

    const account = {

        accountNumber:
            document.getElementById(
                "accountNumber").value,

        accountType:
            document.getElementById(
                "accountType").value,

        balance:
            document.getElementById(
                "balance").value,

        customer: {
            customerId:
                document.getElementById(
                    "customerId").value
        }
    };

    fetch("/accounts", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(account)

    })
    .then(response => response.json())
    .then(data => {

        alert("Account Created");

        loadAccounts();
    });
}

function loadAccounts() {

    fetch("/accounts")

    .then(response => response.json())

    .then(accounts => {

        let rows = "";

        accounts.forEach(account => {

            rows += `
            <tr>
                <td>${account.accountId}</td>
                <td>${account.accountNumber}</td>
                <td>${account.accountType}</td>
                <td>${account.balance}</td>
            </tr>
            `;
        });

        document.getElementById(
            "accountTable").innerHTML = rows;
    });
}