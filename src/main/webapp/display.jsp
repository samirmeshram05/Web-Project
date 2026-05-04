<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

<style>
body {
	background: linear-gradient(135deg,#0f172a,#1e293b);
	color: white;
	font-family: 'Segoe UI', sans-serif;
}

/* 💎 Glass Container */
.container-box {
	background: rgba(255,255,255,0.08);
	backdrop-filter: blur(12px);
	padding: 30px;
	border-radius: 15px;
	box-shadow: 0 0 25px rgba(0,0,0,0.4);
	animation: fadeIn 0.8s ease;
}

/* 🔍 Search */
.search-box input {
	background: rgba(255,255,255,0.2);
	border: none;
	color: white;
}

.search-box input:focus {
	box-shadow: 0 0 8px #00c6ff;
}

/* 📊 Table */
.table {
	border-radius: 10px;
	overflow: hidden;
}

.table thead {
	background: linear-gradient(135deg,#00c6ff,#0072ff);
	color: white;
}

.table tbody tr {
	transition: 0.3s;
}

.table tbody tr:hover {
	background: rgba(255,255,255,0.1);
	transform: scale(1.01);
}

/* 🔘 Buttons */
.btn-sm {
	transition: 0.3s;
}

.btn-sm:hover {
	transform: scale(1.1);
}

/* 🎬 Animation */
@keyframes fadeIn {
	from { opacity: 0; transform: translateY(20px);}
	to { opacity: 1; transform: translateY(0);}
}
</style>

</head>

<body class="container mt-4">

<div class="container-box">

	<h2 class="text-center mb-4">📊 Student Records</h2>

	<!-- 🔍 Search -->
	<form action="display" method="get" class="mb-3 search-box text-center">
		<input type="text" name="name" placeholder="Search by name"
			class="form-control d-inline" style="width: 220px;">
		<button type="submit" class="btn btn-primary ms-2">Search</button>
	</form>

	<table class="table table-bordered table-hover text-center">

		<thead>
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Email</th>
				<th>Course</th>
				<th>Time</th>
				<th>Action</th>
			</tr>
		</thead>

		<tbody>

			<c:if test="${empty student}">
				<tr>
					<td colspan="6" class="text-center text-danger fw-bold">
						No Data Found
					</td>
				</tr>
			</c:if>

			<c:forEach var="std" items="${student}">
				<tr>
					<td>${std.id}</td>
					<td>${std.name}</td>
					<td>${std.email}</td>
					<td>${std.course}</td>
					<td>${std.time}</td>

					<td>
						<a href="display?id=${std.id}"
							class="btn btn-primary btn-sm">Search</a>

						<a href="update?id=${std.id}"
							class="btn btn-success btn-sm">Update</a>

						<a href="delete?id=${std.id}"
							class="btn btn-danger btn-sm">Delete</a>
					</td>
				</tr>
			</c:forEach>

		</tbody>

	</table>

</div>

</body>
</html>