<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 3/6/2026
  Time: 12:28 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/hoc-sinh/sua" method="post">
    <input type="number" name="id" value="${hs.id}" readonly >
    <br>
    <label>Họ tên</label>
    <input type="text" name="hoTen" value="${hs.hoTen}" required>
    <br>
    <label>Giới tính</label>
    <input type="radio" name="gioiTinh" value="False"   ${hs.gioiTinh == false ? "checked" : ""}> Nữ
    <input type="radio" name="gioiTinh" value="True"    ${hs.gioiTinh == true ? "checked" : ""} > Nam
    <br>
    <label>Địa chỉ</label>
    <input type="text" name="diaChi" value="${hs.diaChi}" required>
    <br>
    <label>Tên lớp</label>
    <select name="idLop">
        <c:forEach items="${listLopHoc}" var="lh">
            <option value="${lh.id}" label="${lh.tenLop}" ${hs.lopHoc.id == lh.id ? "selected" : ""}></option>
        </c:forEach>
    </select>
    <br>
    <button>Sua</button>
</form>
</body>
</html>
