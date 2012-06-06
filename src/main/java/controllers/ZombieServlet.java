package controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.*;

public class ZombieServlet extends HttpServlet {
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    response.getWriter().write("Evil Ash like BRAINS!");
  }
}
