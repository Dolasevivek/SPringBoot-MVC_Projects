<%@ page isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<%@ taglib uri= %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Report</title>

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
    margin-top: 30px;
    text-shadow: 1px 1px 3px #bbb;
  }

  table {
    margin: 30px auto;
    border-collapse: collapse;
    width: 85%;
    background-color: white;
    box-shadow: 0 5px 20px rgba(0,0,0,0.15);
    border-radius: 10px;
    overflow: hidden;
  }

  th {
    background-color: #0077b6;
    color: white;
    padding: 12px;
    font-size: 16px;
    text-transform: uppercase;
    letter-spacing: 0.5px;
  }

  td {
    padding: 10px;
    text-align: center;
    color: #333;
  }

  tr:nth-child(even) {
    background-color: #f2f8fc;
  }

  tr:hover {
    background-color: #e0f3ff;
    transition: 0.2s;
  }

  a img {
    vertical-align: middle;
    border-radius: 5px;
    transition: transform 0.2s;
  }

  a img:hover {
    transform: scale(1.15);
  }

  /* Button-style links */
  .btn {
    display: inline-block;
    text-decoration: none;
    color: #fff;
    background-color: #0288d1;
    padding: 12px 18px;
    border-radius: 8px;
    font-weight: 600;
    transition: 0.3s;
  }

  .btn:hover {
    background-color: #01579b;
    box-shadow: 0 4px 12px rgba(0,0,0,0.2);
  }

  .link-section {
    text-align: center;
    margin: 40px 0;
  }

  .link-section img {
    width: 60px;
    height: 60px;
    vertical-align: middle;
    margin-right: 10px;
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

<h1>Employee Report</h1>

<c:choose>
  <c:when test="${!empty empList}">
    <table>
      <tr>
        <th>Emp_Id</th>
        <th>Emp_Name</th>
        <th>Emp_Address</th>
        <th>Emp_Desg</th>
        <th>Emp_Salary</th>
        <th>Emp_GrossSalary</th>
        <th>Emp_NetSalary</th>
        <th>Emp_Operations</th>
      </tr>

      <c:forEach var="Emp" items="${empList}">
        <tr>
          <td>${Emp.empId}</td>
          <td>${Emp.empName}</td>
          <td>${Emp.empAddress}</td>
          <td>${Emp.empDesg}</td>
          <td>${Emp.salary}</td>
          <td>${Emp.grossSalary}</td>
          <td>${Emp.netSalary}</td>
          <td>
            <a href="edit?no=${Emp.empId}">
              <img src="images/edit.jpg" width="30px" height="20px" alt="Edit">
            </a>
            &nbsp;
            <a href="delete?no=${Emp.empId}">
              <img src="images/delete.jpg" width="30px" height="20px" alt="Delete">
            </a>
          </td>
        </tr>
      </c:forEach>
    </table>
   
  </c:when>

  <c:otherwise>
    <h1 style="color:#e53935; text-align:center;">No Records Found</h1>
  </c:otherwise>
</c:choose>

<!-- Action Buttons -->
<div class="link-section">
  <a href="register" class="btn">
    <img src="images/add.jpg" alt="Add"> New Employee
  </a>
  &nbsp;&nbsp;&nbsp;
  <a href="./" class="btn">
    <img src="images/home.jpg" alt="Home"> Home
  </a>
</div>

<footer>© 2025 Employee Management System</footer>

</body>
</html>
