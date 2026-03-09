package com.example.HocSinh.controller;

import com.example.HocSinh.model.HocSinh;
import com.example.HocSinh.model.LopHoc;
import com.example.HocSinh.repo.HocSinhRepository;
import com.example.HocSinh.repo.LopHocRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "Servlet", value = {"/Servlet"
        , "/hoc-sinh/hien-thi"
        , "/hoc-sinh/view-update"
        , "/hoc-sinh/them"
        , "/hoc-sinh/sua"
        , "/hoc-sinh/xoa"

})
public class Servlet extends HttpServlet {
    HocSinhRepository hocSinhRepository = new HocSinhRepository();
    LopHocRepository lopHocRepository = new LopHocRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hoc-sinh/hien-thi")) {
            hienThi(request, response);
        } else if (uri.contains("/hoc-sinh/view-update")) {
            viewUpdate(request, response);
        } else if (uri.contains("/hoc-sinh/xoa")) {
            xoa(request, response);
        }
    }

    private void xoa(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        hocSinhRepository.XoaHocSinh(id);
        response.sendRedirect("/hoc-sinh/hien-thi");
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        request.setAttribute("hs",hocSinhRepository.getById(id));
        request.setAttribute("listHocSinh", hocSinhRepository.getAll());
        request.setAttribute("listLopHoc", lopHocRepository.getAll());
        request.getRequestDispatcher("/view/view-update.jsp").forward(request, response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listHocSinh", hocSinhRepository.getAll());
        request.setAttribute("listLopHoc", lopHocRepository.getAll());
        request.getRequestDispatcher("/view/hien-thi.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hoc-sinh/them")) {
            them(request, response);
        }else if(uri.contains("/hoc-sinh/sua")) {
            sua(request,response);
        }
    }

    private void sua(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        String hoTen = request.getParameter("hoTen");
        Boolean gioiTinh = Boolean.valueOf(request.getParameter("gioiTinh"));
        String diaChi = request.getParameter("diaChi");
        Integer idLop = Integer.valueOf(request.getParameter("idLop"));
        LopHoc lopHoc = lopHocRepository.getById(idLop);
        HocSinh hs = new HocSinh(id,hoTen,gioiTinh,diaChi,lopHoc);
        hocSinhRepository.ThemHocSinh(hs);
        response.sendRedirect("/hoc-sinh/hien-thi");
    }

    private void them(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String hoTen = request.getParameter("hoTen");
        Boolean gioiTinh = Boolean.valueOf(request.getParameter("gioiTinh"));
        String diaChi = request.getParameter("diaChi");
        Integer idLop = Integer.valueOf(request.getParameter("idLop"));
        LopHoc lopHoc = lopHocRepository.getById(idLop);
        HocSinh hs = new HocSinh(null,hoTen,gioiTinh,diaChi,lopHoc);
        hocSinhRepository.ThemHocSinh(hs);
        response.sendRedirect("/hoc-sinh/hien-thi");
    }

}
