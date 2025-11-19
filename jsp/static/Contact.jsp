<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<form action="contact" method="post">
  <div class="col-md-4">
    <label for="validationCustom01" class="form-label">Name</label>
    <input type="text" class="form-control" name="Name" id="Name" value="Mark" required>
    <div class="valid-feedback">

    </div>
  </div><br>
  <div class="col-md-4">
    <label for="validationCustom02" class="form-label">eMail</label>
    <input type="text" class="form-control" name="eMail" id="eMail" value="Otto" required>
    <div class="valid-feedback">

    </div>
  </div><br>
  <div class="col-md-4">
    <label for="validationCustomUsername" class="form-label">phno</label>
    <div class="input-group has-validation">

      <input type="text" class="form-control" id="phno" name="phno" aria-describedby="inputGroupPrepend" required>
      <div class="invalid-feedback">
            </div>
    </div>
  </div><br>
  <div class="col-md-6">
    <label for="validationCustom03" class="form-label">age</label>
    <input type="text" class="form-control" id="age" name="age" required>
    <div class="invalid-feedback">

    </div>
  </div><br>
  <input type="submit" value="submit"/>
</form>
</body>
</html>