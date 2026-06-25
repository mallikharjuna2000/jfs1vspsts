<!DOCTYPE html>
<html>
<head>
<title>Add Employee</title>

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
	background: linear-gradient(135deg, #667eea, #764ba2);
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
	border-color: #667eea;
}

.btn-save {
	width: 100%;
	padding: 12px;
	margin-top: 20px;
	border: none;
	border-radius: 8px;
	background: #28a745;
	color: white;
	font-size: 16px;
	cursor: pointer;
}

.btn-save:hover {
	background: #218838;
}

.back {
	display: block;
	text-align: center;
	margin-top: 15px;
	text-decoration: none;
	color: #667eea;
}
</style>

</head>

<body>

	<div class="card">

		<h2>Add Employee</h2>

		<form action="/employees" method="post">

			<label>Name</label> <input type="text" name="name" required>

			<label>Salary</label> <input type="number" step="0.01" name="salary"
				required> <label>Designation</label> <input type="text"
				name="designation" required>

			<button type="submit" class="btn-save">Save Employee</button>

			<a href="/employees" class="back"> Back to Employee List </a>

		</form>

	</div>

</body>
</html>