<!DOCTYPE html>
<html>
<head>
    <title>Beauty Product – Index Page</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #fce4ec;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #d81b60;
        }

        .form-container {
            width: 400px;
            margin: auto;
            background: #ffffff;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px #bdbdbd;
        }

        label {
            font-weight: bold;
            color: #ad1457;
        }

        input, textarea {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            margin-bottom: 15px;
            border: 1px solid #d81b60;
            border-radius: 5px;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #d81b60;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }

        button:hover {
            background: #ad1457;
        }
    </style>

    <script>
        function validateForm() {
            const price = document.forms["productForm"]["price"].value;
            const quantity = document.forms["productForm"]["quantity"].value;

            if (isNaN(price) || price <= 0) {
                alert("Price must be a positive number!");
                return false;
            }


            return true;
        }
    </script>

</head>
<body>

<h2>Beauty Product Entry</h2>

<div class="form-container">

    <form action="beauty" method="post" >
<div>
        <label>Product ID:<span style="color:red">*</span></label>
        <input type="number" name="id" required>
        </div>
<div>
        <label>Product Name:<span style="color:red">*</span></label>
        <input type="text" name="name" required>
        </div>

<div class="mb-3">
    <label class="form-label">Brand <span style="color:red">*</span></label>
    <select id="brand" name="brand" class="form-select" required>
        <option value="">-- Select Brand --</option>
        <option value="Kay">Kay</option>
        <option value="Nykaa">Nykaa</option>
        <option value="Maybelline">Maybelline</option>
        <option value="Dot and Key">Dot and Key</option>
        <option value="L’Oreal">L’Oreal</option>
        <option value="Lakme">Lakme</option>
        <option value="MAC">MAC</option>
        <option value="Huda Beauty">Huda Beauty</option>
        <option value="MamaEarth">MamaEarth</option>
    </select>
</div><br>

<br><div>
        <label>Price:<span style="color:red">*</span></label>
        <input type="text" name="price" required>
</div>
<br>
<div class="mb-3">
    <label class="form-label">Category <span style="color:red">*</span></label>
    <select id="category" name="category" class="form-select" required>
        <option value="">-- Select Category --</option>
        <option value="Haircare">Haircare</option>
        <option value="Skincare">Skincare</option>
        <option value="Makeup">Makeup</option>
        <option value="Nail Art">Nail Art</option>
        <option value="Fragrance">Fragrance</option>
        <option value="Body Care">Body Care</option>
        <option value="All">All</option>
    </select>
</div>
<br>
<div>

        <label>Description:<span style="color:red">*</span></label>
        <textarea name="description" rows="4" required></textarea>
</div>
        <button type="submit">Save Product</button>
    </form>

</div>

</body>
</html>
