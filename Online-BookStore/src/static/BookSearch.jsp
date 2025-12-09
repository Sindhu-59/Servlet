<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Book Search Form</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">
    <h2>Book Search Form</h2>

    <form action="edit" method="get">

        <div class="mb-3">
            <label for="phone" class="form-label">Phone:</label>
            <input type="text" class="form-control" name="phone" id="phone">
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
            <h4>Search Result</h4>

            Phone: ${dto.phone}
            <br>
            <a href="edit?phone=${dto.phone}" class="btn btn-warning mt-2">Edit</a>
        </c:if>

        <span style="color:red;">${message}</span>

    </form>

</div>


</body>
</html>
