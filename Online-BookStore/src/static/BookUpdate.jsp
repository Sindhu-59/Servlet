<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Update Form</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">


</head>

<body>
    <div class="form-container">
        <h2>Book Update Form</h2>

        <!-- TEST : ${editDTO} -->
        <form action="bookUpdate" method="post">

            <div class="mb-3">
                <label for="title" class="form-label">Book Title:</label>
                <input type="text" class="form-control" name="title" id="title"
                       value="${editDTO.title}" placeholder="Enter book title">
            </div>

            <div class="mb-3">
                <label for="author" class="form-label">Author:</label>
                <input type="text" class="form-control" name="author" id="author"
                       value="${editDTO.author}" placeholder="Enter author name">
            </div>

            <div class="mb-3">
                <label for="category" class="form-label">Category:</label>
                <select class="form-select" name="category" id="category">
                    <option value="">Select</option>
                    <option value="Fiction">Kannada</option>
                    <option value="Science">Hindi</option>
                    <option value="History">Telugu</option>
                    <option value="Biography">Tamil</option>
                    <option value="Fantasy">English</option>

                </select>
            </div>

            <div class="mb-3">
                <label for="price" class="form-label">Price (₹):</label>
                <input type="number" class="form-control" name="price" id="price"
                       value="${editDTO.price}" placeholder="Enter price">
            </div>

            <div class="d-grid">
                <button type="submit" class="btn btn-primary btn-lg">Update Book</button>
            </div>
        </form>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    <!-- JS VALIDATION -->
    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const form = document.querySelector("form");

            form.addEventListener("submit", function (e) {
                let valid = true;

                document.querySelectorAll(".text-danger").forEach(el => el.remove());

                const title = document.getElementById("title").value.trim();
                const author = document.getElementById("author").value.trim();
                const genre = document.getElementById("category").value;
                const price = parseFloat(document.getElementById("price").value);

                if (title.length < 3) {
                    showError("title", "Title must be at least 3 characters long.");
                    valid = false;
                }

                if (author.length < 3) {
                    showError("author", "Author name must be at least 3 characters long.");
                    valid = false;
                }

                if (category === "") {
                    showError("genre", "Please select a category");
                    valid = false;
                }


                if (isNaN(price) || price <= 0) {
                    showError("price", "Price must be a positive value.");
                    valid = false;
                }


                if (!valid) e.preventDefault();
            });

            function showError(id, message) {
                const input = document.getElementById(id);
                const error = document.createElement("div");
                error.className = "text-danger small mt-1";
                error.innerText = message;
                input
