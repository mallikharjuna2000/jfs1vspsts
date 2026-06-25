<!DOCTYPE html>
<html>
<head>
<title>Update Employee</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: 'Segoe UI', sans-serif;
}

body {
	height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	background: linear-gradient(135deg, #2193b0, #6dd5ed);
}

.card {
	width: 450px;
	background: white;
	padding: 30px;
	border-radius: 15px;
	box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}

h2 {
	text-align: center;
	margin-bottom: 25px;
	color: #333;
}

label {
	display: block;
	margin-top: 10px;
	font-weight: bold;
}

input {
	width: 100%;
	padding: 12px;
	margin-top: 5px;
	border: 1px solid #ccc;
	border-radius: 8px;
}

input:focus {
	outline: none;
	border-color: #2193b0;
}

.btn-update {
	width: 100%;
	padding: 12px;
	margin-top: 20px;
	border: none;
	border-radius: 8px;
	background: #1976d2;
	color: white;
	font-size: 16px;
	cursor: pointer;
}

.btn-update:hover {
	background: #1565c0;
}

.back {
	display: block;
	text-align: center;
	margin-top: 15px;
	text-decoration: none;
	color: #1976d2;
}
</style>

</head>

<body>

	<div class="card">

		<h2>Update Employee</h2>

		<form action="/employees/${employee.id}" method="post">

			<input type="hidden" name="id" value="${employee.id}"> <label>Name</label>
			<input type="text" name="name" value="${employee.name}" required>

			<label>Salary</label> <input type="number" step="0.01" name="salary"
				value="${employee.salary}" required> <label>Designation</label>
			<input type="text" name="designation" value="${employee.designation}"
				required>

			<button type="submit" class="btn-update">Update Employee</button>

			<a href="/employees" class="back"> Back to Employee List </a>

		</form>

	</div>

</body>
</html>