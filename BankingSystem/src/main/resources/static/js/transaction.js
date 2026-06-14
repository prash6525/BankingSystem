function loadTransactions() {

    fetch("/transactions")

    .then(response => response.json())

    .then(transactions => {

        let rows = "";

        transactions.forEach(transaction => {

            rows += `
                <tr>
                    <td>${transaction.transactionId}</td>
                    <td>${transaction.transactionType}</td>
                    <td>${transaction.fromAccount ?? "-"}</td>
                    <td>${transaction.toAccount ?? "-"}</td>
                    <td>${transaction.amount}</td>
                    <td>${transaction.transactionDate}</td>
                </tr>
            `;
        });

        document.getElementById(
            "transactionTable").innerHTML = rows;
    })

    .catch(error => {

        console.error(error);

        alert("Failed to load transactions");
    });
}