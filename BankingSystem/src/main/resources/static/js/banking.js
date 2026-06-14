function depositMoney() {

    const depositRequest = {

        accountNumber:
            document.getElementById(
                "depositAccountNumber").value,

        amount:
            document.getElementById(
                "depositAmount").value
    };

    fetch("/accounts/deposit", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(depositRequest)

    })
    .then(response => response.json())
    .then(data => {

        alert("Deposit Successful");

        console.log(data);

    })
    .catch(error => {

        console.error(error);

        alert("Deposit Failed");
    });
}


function withdrawMoney() {

    const withdrawRequest = {

        accountNumber:
            document.getElementById(
                "withdrawAccountNumber").value,

        amount:
            document.getElementById(
                "withdrawAmount").value
    };

    fetch("/accounts/withdraw", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(withdrawRequest)

    })
    .then(response => response.json())
    .then(data => {

        alert("Withdrawal Successful");

        console.log(data);

    })
    .catch(error => {

        console.error(error);

        alert("Withdrawal Failed");
    });
}


function transferMoney() {

    const transferRequest = {

        fromAccount:
            document.getElementById(
                "fromAccount").value,

        toAccount:
            document.getElementById(
                "toAccount").value,

        amount:
            document.getElementById(
                "transferAmount").value
    };

    fetch("/accounts/transfer", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(transferRequest)

    })
    .then(response => response.text())
    .then(data => {

        alert(data);

        console.log(data);

    })
    .catch(error => {

        console.error(error);

        alert("Transfer Failed");
    });
}