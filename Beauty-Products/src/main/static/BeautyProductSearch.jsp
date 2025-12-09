<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Product Search Form</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- ================== CSS ================== -->
    <style>
        body {
            background-color: #f5f7fa;
            font-family: Arial, sans-serif;
        }

        .container {
            background: #ffffff;
            padding: 30px;
            border-radius: 12px;
            margin-top: 40px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }

        h2 {
            color: #333;
            font-weight: 600;
            margin-bottom: 20px;
        }

        .form-label {
            font-weight: bold;
            color: #444;
        }

        hr {
            margin-top: 25px;
            margin-bottom: 15px;
        }

        .result-box {
            background: #eef7ff;
            padding: 15px;
            border-left: 4px solid #0d6efd;
            border-radius: 8px;
            margin-top: 10px;
        }
    </style>

</head>
<body>

<div class="container mt-4">
    <h2>Product Search Form</h2>

    <form id="searchForm" action="search" method="get">

        <div class="mb-3">
            <label for="name" class="form-label">Name:</label>
            <input type="text" class="form-control" name="name" id="name">
        </div>

        <div class="row">
            <div class="col">
                <input type="submit" value="Submit" name="submit" class="btn btn-primary btn-lg"/>
            </div>
            <div class="col">
                <input type="reset" value="Clear" class="btn btn-secondary btn-lg"/>
            </div>
        </div>

        <c:if test="${dto != null}">
            <hr>
            <div class="result-box">
                <h4>Search Result</h4>
                <strong>Name:</strong> ${dto.name}
                <br>
                <a href="edit?name=${dto.name}" class="btn btn-warning mt-2">Edit</a>
            </div>
        </c:if>

        <span style="color:red; font-weight:bold;">${message}</span>

    </form>
</div>

<!-- ================== JavaScript ================== -->
<script>
    // Form validation before submit
    document.getElementById("searchForm").addEventListener("submit", function(event) {
        let name = document.getElementById("name").value.trim();

        if (name === "") {
            alert("Please enter a product name before searching.");
            event.preventDefault();
        }
    });
</script>

</body>
</html>
