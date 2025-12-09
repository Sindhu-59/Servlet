<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Beauty Product</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background-color: #fce4ec;
        }

        .card {
            margin-top: 30px;
            box-shadow: 0 0 10px #bdbdbd;
            border-radius: 10px;
        }

        .btn-pink {
            background-color: #d81b60;
            color: white;
        }

        .btn-pink:hover {
            background-color: #ad1457;
        }
    </style>
</head>

<body>

<div class="container">
    <div class="card p-4">

        <h3 class="text-center text-danger">Update Beauty Product</h3>

        <form action="update" method="post">


            <div class="mb-3">
                <label class="form-label">Product ID</label>
                <input type="text" class="form-control" name="id"
                       value="${editDTO.id}" readonly>
            </div>

            <!-- Name -->
            <div class="mb-3">
                <label class="form-label">Product Name</label>
                <input type="text" class="form-control" name="name"
                       value="${editDTO.name}" required disabled>
            </div>

            <!-- Brand -->
            <div class="mb-3">
                <label class="form-label">Brand</label>
                <select class="form-select" name="brand" required>
                    <option value="">-- Select Brand --</option>
                    <option ${editDTO.brand == 'Kay' ? 'selected' : ''}>Kay</option>
                    <option ${editDTO.brand == 'Nykaa' ? 'selected' : ''}>Nykaa</option>
                    <option ${editDTO.brand == 'Maybelline' ? 'selected' : ''}>Maybelline</option>
                    <option ${editDTO.brand == 'Dot and Key' ? 'selected' : ''}>Dot and Key</option>
                    <option ${editDTO.brand == 'L’Oreal' ? 'selected' : ''}>L’Oreal</option>
                </select>
            </div>


            <div class="mb-3">
                <label class="form-label">Price</label>
                <input type="number" step="0.1" class="form-control" name="price"
                       value="${editDTO.price}" required>
            </div>


            <div class="mb-3">
                <label class="form-label">Category</label>
                <select class="form-select" name="category" required>
                    <option value="">-- Select Category --</option>
                    <option ${editDTO.category == 'Haircare' ? 'selected' : ''}>Haircare</option>
                    <option ${editDTO.category == 'Skincare' ? 'selected' : ''}>Skincare</option>
                    <option ${editDTO.category == 'Makeup' ? 'selected' : ''}>Makeup</option>
                    <option ${editDTO.category == 'Nail Art' ? 'selected' : ''}>Nail Art</option>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Description</label>
                <textarea class="form-control" name="description" rows="4"
                          required>${editDTO.description}</textarea>
            </div>

            <button type="submit" class="btn btn-pink w-100">Update</button>

        </form>

    </div>
</div>

</body>
</html>
