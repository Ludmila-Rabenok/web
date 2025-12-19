package by.rabenok.web.controller;

import by.rabenok.web.command.Command;
import by.rabenok.web.command.CommandType;
import by.rabenok.web.exception.CommandException;
import by.rabenok.web.exception.ServiceException;
import by.rabenok.web.pool.ConnectionPool;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet(name = "helloServlet", urlPatterns = "/controller")
public class Controller extends HttpServlet {
//  static final Logger LOGGER;
//  public void init() {
//    ConnectionPool.getInstance();
//    //logger
//  }

  public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    response.setContentType("text/html");

    String commandStr = request.getParameter("command");
    Command command = CommandType.define(commandStr);
    String page;
    try {
      page = command.execute(request);
      request.getRequestDispatcher(page).forward(request, response);
    }
//    request.sendRedirect(page);
    catch (ServiceException e) {
//      response.sendError(500);//1
//      throw new ServletException(e);//2
      request.setAttribute("error-msg", e.getCause());//3
      request.getRequestDispatcher("pages/error/error_500.jsp").forward(request, response);//3
    }
  }
}