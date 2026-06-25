<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<title>Employee Management System</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    background:#f4f6f9;
    padding:30px;
}

.container{
    width:70%;
    margin:auto;
}

h2{
    text-align:center;
    margin-bottom:20px;
    color:#2c3e50;
}

.btn-add{
    display:inline-block;
    padding:12px 20px;
    background:#28a745;
    color:white;
    text-decoration:none;
    border-radius:8px;
    margin-bottom:20px;
}

.employee-card{
    background:white;
    border-radius:12px;
    padding:20px;
    margin-bottom:20px;
    box-shadow:0 4px 15px rgba(0,0,0,0.1);
    border-left:6px solid #1976d2;
}

.row{
    margin-bottom:10px;
}

.label{
    font-weight:bold;
    color:#1e3c72;
    display:inline-block;
    width:120px;
}

.value{
    color:#333;
}

.actions{
    margin-top:15px;
}

.btn-edit{
    background:#2196f3;
    color:white;
    padding:8px 15px;
    text-decoration:none;
    border-radius:5px;
}

.btn-delete{
    background:#f44336;
    color:white;
    padding:8px 15px;
    text-decoration:none;
    border-radius:5px;
    margin-left:10px;
}

.btn-edit:hover{
    background:#1976d2;
}

.btn-delete:hover{
    background:#d32f2f;
}

</style>

</head>
<body>

<div class="container">

<h2>Employee Management System</h2>

<a href="/employees/new" class="btn-add">
    + Add Employee
</a>

<c:forEach items="${employees}" var="employee">

<div class="employee-card">

    <div class="row">
        <span class="label">ID :</span>
        <span class="value">${employee.id}</span>
    </div>

    <div class="row">
        <span class="label">Name :</span>
        <span class="value">${employee.name}</span>
    </div>

    <div class="row">
        <span class="label">Salary :</span>
        <span class="value">${employee.salary}</span>
    </div>

    <div class="row">
        <span class="label">Designation :</span>
        <span class="value">${employee.designation}</span>
    </div>

    <div class="actions">

        <a class="btn-edit"
           href="/employees/${employee.id}/edit">
           Edit
        </a>

        <a class="btn-delete"
           href="/employees/${employee.id}/delete"
           onclick="return confirm('Are you sure?');">
           Delete
        </a>

    </div>

</div>

</c:forEach>

</div>

</body>
</html>