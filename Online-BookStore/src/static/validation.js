function $(id) {
    return document.getElementById(id);
}

function validateForm() {
    let valid = true;

    // ID validation
    let id = $("id").value.trim();
    if (id === "" || isNaN(id) || id <= 0) {
        $("idError").innerHTML = "Enter valid book ID";
        valid = false;
    } else {
        $("idError").innerHTML = "";
    }

    // Title validation
    let title = $("title").value.trim();
    if (title === "") {
        $("titleError").innerHTML = "Enter book title";
        valid = false;
    } else {
        $("titleError").innerHTML = "";
    }

    // Author validation
    let author = $("author").value.trim();
    if (author === "") {
        $("authorError").innerHTML = "Enter author name";
        valid = false;
    } else {
        $("authorError").innerHTML = "";
    }

    // Category validation
    if ($("category").value === "" || $("category").value === "0") {
        $("categoryError").innerHTML = "Select category";
        valid = false;
    } else {
        $("categoryError").innerHTML = "";
    }

    // Price validation
    let price = $("price").value.trim();
    if (price === "" || isNaN(price) || price <= 0) {
        $("priceError").innerHTML = "Enter valid price";
        valid = false;
    } else {
        $("priceError").innerHTML = "";
    }

    // Enable submit button only if all fields are valid
    $("submitBtn").disabled = !valid;
}

window.onload = function () {
    const fields = ["id", "title", "author", "category", "price"];
    fields.forEach(id => $(id).addEventListener("input", validateForm));
};
