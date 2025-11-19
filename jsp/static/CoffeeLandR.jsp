<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<form action="land" method="post">

  <div class="col-md-6">
    <label for="inputEmail4" class="form-label">SizeByAcre</label>
    <input type="text" class="form-control" id="SizeByAcre" name="SizeByAcre">
  </div>
  <div>
<label for="range1" class="form-label">Yeild</label>
<input type="text" class="form-range" id="Yeild" name="Yeild">
</div>
  <div class="col-md-6">
    <label for="inputPassword4" class="form-label">TotalPlants </label>
    <input type="text" class="form-control" id="TotalPlants " name="TotalPlants ">
  </div>
  <div class="col-12">
    <label for="inputAddress" class="form-label">Expenditure </label>
    <input type="text" class="form-control" id="Expenditure " placeholder="1234 Main St" name="Expenditure ">
  </div>
  <div class="col-12">
    <label for="inputAddress2" class="form-label">ProfitMade</label>
    <input type="text" class="form-control" id="ProfitMade" name="ProfitMade">
  </div>
  <div class="col-md-6">
    <label for="inputCity" class="form-label">FertilizerQuantityUsed</label>
    <input type="text" class="form-control" id="FertilizerQuantityUsed" name="FertilizerQuantityUsed">
  </div>

  <div class="col-md-2">
    <label for="inputZip" class="form-label">CoffeeLandResult </label>
    <input type="text" class="form-control" id="CoffeeLandResult" name="CoffeeLandResult ">
  </div>

  <div class="col-12">
    <button type="submit" class="btn btn-primary">Submit</button>
  </div>

</form>
</body>
</html>