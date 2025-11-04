<%@ page isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Registration</title>

<style>
  body {
    font-family: "Segoe UI", Arial, sans-serif;
    background: linear-gradient(to right, #d9f3ff, #f9f9ff);
    margin: 0;
    padding: 0;
  }

  h1 {
    text-align: center;
    color: #0077b6;
    margin-top: 30px;
    text-shadow: 1px 1px 3px #bbb;
  }

  form {
    width: 400px;
    margin: 40px auto;
    background-color: white;
    border-radius: 12px;
    padding: 30px;
    box-shadow: 0 6px 20px rgba(0,0,0,0.15);
  }

  table {
    width: 100%;
    border-collapse: collapse;
  }

  td {
    padding: 10px;
    color: #333;
    font-size: 15px;
  }

  input[type="text"], input[type="number"], input[type="email"], 
  input[type="password"], textarea, select {
    width: 95%;
    padding: 8px;
    border: 1px solid #ccc;
    border-radius: 6px;
    font-size: 15px;
    transition: 0.3s;
  }

  input[type="text"]:focus, input[type="number"]:focus, 
  input[type="email"]:focus, textarea:focus, select:focus {
    border-color: #0288d1;
    box-shadow: 0 0 5px rgba(2,136,209,0.3);
    outline: none;
  }

  input[type="submit"], input[type="reset"] {
    background-color: #0288d1;
    color: white;
    border: none;
    padding: 10px 20px;
    border-radius: 8px;
    font-weight: 600;
    cursor: pointer;
    margin: 5px;
    transition: 0.3s;
  }

  input[type="submit"]:hover {
    background-color: #01579b;
    box-shadow: 0 4px 10px rgba(0,0,0,0.2);
  }

  input[type="reset"]:hover {
    background-color: #999;
  }

  .btn-section {
    text-align: center;
    margin-top: 20px;
  }

  .link-section {
    text-align: center;
    margin: 30px;
  }

  .link-section a {
    text-decoration: none;
    background-color: #0077b6;
    color: white;
    padding: 10px 20px;
    border-radius: 8px;
    font-weight: 600;
    transition: 0.3s;
  }

  .link-section a:hover {
    background-color: #01579b;
    box-shadow: 0 4px 10px rgba(0,0,0,0.2);
  }

  footer {
    text-align: center;
    color: #555;
    font-size: 14px;
    margin-bottom: 20px;
  }
</style>
</head>

<body>

<h1>Employee Registration Page</h1>

<frm:form action="register" method="POST" modelAttribute="emp">
  <table>
    <tr>
      <td><label for="empName">Name:</label></td>
      <td><frm:input path="empName" id="empName" /></td>
    </tr>
    <tr>
      <td><label for="empAddress">Address:</label></td>
      <td><frm:input path="empAddress" id="empAddress" /></td>
    </tr>
    <tr>
      <td><label for="empDesg">Designation:</label></td>
      <td><frm:input path="empDesg" id="empDesg" /></td>
    </tr>
    <tr>
      <td><label for="salary">Salary:</label></td>
      <td><frm:input path="salary" id="salary" /></td>
    </tr>
  </table>

  <div class="btn-section">
    <input type="submit" value="Register Employee" />
    <input type="reset" value="Cancel" />
  </div>
</frm:form>

<div class="link-section">
  <a href="./">🏠 Home</a>
  &nbsp;&nbsp;
  <a href="report">📋 View Report</a>
</div>

<footer>© 2025 Employee Management System</footer>

</body>
</html>
