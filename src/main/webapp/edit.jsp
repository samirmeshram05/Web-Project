<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

<style>
body {
    margin: 0;
    height: 100vh;
    background: linear-gradient(135deg,#0f172a,#1e293b);
    font-family: 'Segoe UI', sans-serif;
    display: flex;
    justify-content: center;
    align-items: center;
}

/* 💎 Glass Card */
.form-container {
    padding: 30px;
    border-radius: 20px;
    background: rgba(255,255,255,0.08);
    backdrop-filter: blur(12px);
    box-shadow: 0 0 30px rgba(0,0,0,0.4);
    width: 380px;
}

/* Inputs */
input {
    background: rgba(255,255,255,0.2) !important;
    border: none !important;
    color: white !important;
    transition: 0.3s;
}

input:focus {
    box-shadow: 0 0 8px #00c6ff;
}

/* Buttons */
.btn-success {
    background: linear-gradient(135deg,#00c6ff,#0072ff);
    border: none;
}

.btn-success:hover {
    transform: scale(1.1);
}

/* Success Animation */
.success {
    display: none;
    color: #00ffcc;
    text-align: center;
    margin-top: 10px;
    animation: fadeIn 0.5s ease;
}

@keyframes fadeIn {
    from {opacity:0;}
    to {opacity:1;}
}
</style>

</head>

<body>

<div class="form-container">

<h2 class="text-center text-white mb-3">✏️ Update Form</h2>

<form id="updateForm" action="update" method="post">

<div class="mb-2">
<label class="text-white">ID:</label>
<input type="text" name="id" class="form-control"
value="${student.id}" readonly>
</div>

<div class="mb-2">
<label class="text-white">Name:</label>
<input type="text" name="name" id="name"
class="form-control" value="${student.name}" required>
</div>

<div class="mb-2">
<label class="text-white">Email:</label>
<input type="email" name="email" id="email"
class="form-control" value="${student.email}" required>
</div>

<div class="mb-2">
<label class="text-white">Course:</label>
<input type="text" name="course"
class="form-control" value="${student.course}" required>
</div>

<div class="mb-2">
<label class="text-white">Time:</label>
<!-- ✅ Improved time picker -->
<input type="time" name="time"
class="form-control" value="${student.time}" required>
</div>

<div class="text-center mt-3">
<button type="submit" class="btn btn-success">Update</button>
<a href="display" class="btn btn-secondary">Cancel</a>
</div>

</form>

<div id="successMsg" class="success">
✅ Updated Successfully!
</div>

</div>

<script>

/* ✅ Live Validation */
document.getElementById("email").addEventListener("input", function(){
    this.style.border = this.value.includes("@") ? "2px solid green" : "2px solid red";
});

document.getElementById("name").addEventListener("input", function(){
    this.style.border = this.value.length > 2 ? "2px solid green" : "2px solid red";
});

/* ✅ Confirmation Popup */
document.getElementById("updateForm").addEventListener("submit", function(e){
    let confirmUpdate = confirm("Are you sure you want to update?");
    
    if(!confirmUpdate){
        e.preventDefault();
        return;
    }

    /* ✅ Success Animation */
    setTimeout(()=>{
        document.getElementById("successMsg").style.display = "block";
    },300);
});

</script>

</body>
</html>