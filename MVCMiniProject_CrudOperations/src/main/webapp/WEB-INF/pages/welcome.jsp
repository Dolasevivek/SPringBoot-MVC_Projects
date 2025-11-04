<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home | Spring Boot MVC Mini Project</title>

<style>
  body {
    font-family: "Segoe UI", Arial, sans-serif;
    background: linear-gradient(to right, #d9f3ff, #f9f9ff);
    margin: 0;
    padding: 0;
  }

  h1 {
    text-align: center;
    color: #d81b60;
    margin-top: 60px;
    text-shadow: 1px 1px 3px #bbb;
  }

  .content {
    text-align: center;
    margin-top: 60px;
  }

  a {
    display: inline-block;
    text-decoration: none;
    background-color: #0288d1;
    color: white;
    padding: 14px 24px;
    border-radius: 10px;
    font-size: 18px;
    font-weight: 600;
    transition: 0.3s;
  }

  a img {
    width: 80px;
    height: 80px;
    vertical-align: middle;
    margin-right: 12px;
    border-radius: 8px;
  }

  a:hover {
    background-color: #01579b;
    box-shadow: 0 4px 12px rgba(0,0,0,0.2);
    transform: scale(1.05);
  }

  footer {
    text-align: center;
    color: #555;
    font-size: 14px;
    margin-top: 80px;
    margin-bottom: 20px;
  }
</style>
</head>

<body>

<h1>Welcome to Spring Boot MVC Mini Project</h1>

<div class="content">
  <a href="report">
    <img src="images/Report.jpg" alt="Report"> Generate Report
  </a>
</div>

<footer>© 2025 Employee Management System</footer>

</body>
</html>
