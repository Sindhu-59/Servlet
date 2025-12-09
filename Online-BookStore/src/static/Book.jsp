<html>
<head>
    <title>BookStore Form</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5 p-4 bg-white shadow rounded" style="max-width: 600px">
    <h3 class="text-center mb-4">BookStore Form</h3>

    <form action="book" method="post">

        <div class="mb-3">
            <label class="form-label">Id <span style="color:red">*</span></label>
            <input type="id" id="id" class="form-control" name="id">

        </div>
<br>
        <div class="mb-3">
            <label class="form-label">Title <span style="color:red">*</span></label><br>
            <input type="text" id="title" name="title">

            <br>

        </div>

        <div class="mb-3">
            <label class="form-label">Author <span style="color:red">*</span></label>
            <input type="text" name="author" id="author" class="form-control" name="author">
            </div>


        <div class="mb-3">
            <label class="form-label">Price <span style="color:red">*</span></label>
            <input type="text" id="price" class="form-control" name="price">

        </div>

         <div class="mb-3">
                    <label class="form-label">Phone <span style="color:red">*</span></label>
                    <input type="text" id="phone" class="form-control" name="phone">

                </div>


        <div class="mb-3">
            <label class="form-label">Category <span style="color:red">*</span></label>
            <select id="category" name="category" class="form-select">
                <option value="0">Select</option>
                <option>Kannada</option>
                <option>Hindi</option>
                <option>Tamil</option>
                <option>Telugu</option>
                <option>English</option>
            </select>

        </div>

        <!-- Submit -->
        <button id="submitBtn" class="btn btn-primary w-100" >Submit</button>

    </form>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
<script src="validation.js"></script>
</body>
</html>
