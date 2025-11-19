<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<form action="feedback" method="post">

  <div class="col-md-6">
    <label for="inputEmail4" class="form-label">name</label>
    <input type="text" class="form-control" id="name" name="name">
  </div>
  <div>
<label for="range1" class="form-label">email</label>
<input type="text" class="form-range" id="email" name="email">
</div>
  <div class="col-md-6">
    <label for="text" class="form-label">comments</label>
    <input type="text" class="form-control" id="comments " name="comments ">
  </div>
  <div class="col-12">
    <label for="text" class="form-label">rating </label>
    <input type="text" class="form-control" id="rating "  name="rating"">
  </div>

  <div class="col-12">
    <button type="submit" class="btn btn-primary">Submit</button>
  </div>

</form>
</body>
</html>