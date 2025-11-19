<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<form action="cafe" method="post">

  <div class="col-md-6">
    <label for="inputEmail4" class="form-label">name</label>
    <input type="text" class="form-control" id="name" name="name">
  </div>
  <div>
<label for="range1" class="form-label">Type</label>
<input type="text" class="form-range" id="type" name="type">
</div>
  <div class="col-md-6">
    <label for="text" class="form-label">price</label>
    <input type="text" class="form-control" id="price " name="price ">
  </div>
  <div class="col-12">
    <label for="text" class="form-label">location </label>
    <input type="text" class="form-control" id="location "  name="location ">
  </div>
  <div class="col-12">
    <label for="inputAddress2" class="form-label">FranchiseName</label>
    <input type="text" class="form-control" id="FranchiseName" name="FranchiseName">
  </div>
  <div class="col-md-6">
    <label for="inputCity" class="form-label">GstNo</label>
    <input type="text" class="form-control" id="GstNo" name="GstNo">
  </div>

  <div class="col-12">
    <button type="submit" class="btn btn-primary">Submit</button>
  </div>

</form>
</body>
</html>