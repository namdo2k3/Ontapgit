<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 3/5/2026
  Time: 11:05 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>HAHHAHAHAHA</h1>
<form action="/hoc-sinh/them" method="post">
    <label>Họ tên</label>
    <input type="text" name="hoTen" required>
    <br>
    <label>Giới tính</label>
    <input type="radio" name="gioiTinh" value="False" required> Nữ
    <input type="radio" name="gioiTinh" value="True" > Nam
    <br>
    <label>Địa chỉ</label>
    <input type="text" name="diaChi" required>
    <br>
    <label>Tên lớp</label>
    <select name="idLop">
        <c:forEach items="${listLopHoc}" var="lh">
            <option value="${lh.id}" label="${lh.tenLop}"></option>
        </c:forEach>
    </select>
    <br>
    <button>Add</button>
</form>
<table border="1" style="border-collapse: collapse">
    <thead>
        <th>Id</th>
        <th>Họ tên</th>
        <th>Giới tính</th>
        <th>Địa chỉ</th>
        <th>Tên lớp</th>
        <th>Khối</th>
        <th>Hành động</th>
    </thead>
    <tbody>
        <c:forEach items="${listHocSinh}" var="hs">
            <tr>
                <td>${hs.id}</td>
                <td>${hs.hoTen}</td>
                <td>${hs.gioiTinh == false ? "Nữ" : "Nam"}</td>
                <td>${hs.diaChi}</td>
                <td>${hs.lopHoc.tenLop}</td>
                <td>${hs.lopHoc.khoi}</td>
                <td><a href="/hoc-sinh/xoa?id=${hs.id}"><button>Xoa</button></a>
                <a href="/hoc-sinh/view-update?id=${hs.id}"><button>Sua</button></a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>
</body>
</html>
