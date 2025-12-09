<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Product Submission</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5 p-4 bg-white shadow rounded" style="max-width: 600px;">
    <h3 class="text-center mb-4">Form Submitted Successfully</h3>
    <p><strong>Success:</strong> ${successMessage}</p>
    <p><strong>Error:</strong> ${errorMessage}</p>
    <p><strong>name:</strong> ${name}</p>
     <p><strong>brand:</strong> ${brand}</p>
    <p><strong>price:</strong> ${price}</p>
    <p><strong>category:</strong> ${category}</p>
    <p><strong>description:</strong> ${description}</p>
 <p class="text-center text-success">
         Your details were submitted successfully!
    </p>

</div>

</body>
</html>