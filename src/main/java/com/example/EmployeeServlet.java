package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.naming.*;
import javax.sql.DataSource;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServlet extends HttpServlet {

    private DataSource dataSource;

    @Override
    public void init() throws ServletException {
        try {
            Context ctx = new InitialContext();
            dataSource = (DataSource) ctx.lookup("java:/jdbc/EmployeeDS");
        } catch (Exception e) {
            throw new ServletException("Cannot initialize DataSource", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name != null && !name.trim().isEmpty()) {
            try (Connection con = dataSource.getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO names(name) VALUES(?)")) {
                ps.setString(1, name);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
        resp.sendRedirect("list.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<String> names = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT name FROM names")) {
            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.setAttribute("names", names);
        RequestDispatcher rd = req.getRequestDispatcher("list.jsp");
        rd.forward(req, resp);
    }
}


