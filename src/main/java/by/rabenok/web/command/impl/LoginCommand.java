package by.rabenok.web.command.impl;

import by.rabenok.web.command.Command;
import by.rabenok.web.controller.constant.RequestAttributeName;
import by.rabenok.web.controller.constant.RequestParameterName;
import by.rabenok.web.controller.constant.PagePath;
import by.rabenok.web.exception.ServiceException;
import by.rabenok.web.service.UserService;
import by.rabenok.web.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;

public class LoginCommand implements Command {
  @Override
  public String execute(HttpServletRequest request) throws ServiceException {
    String login = request.getParameter(RequestParameterName.LOGIN);
    String password = request.getParameter(RequestParameterName.PASS);
    UserService userService = UserServiceImpl.getInstance();
    String page;
    if (userService.authenticate(login, password)) {
      request.setAttribute(RequestAttributeName.USER, login);
      page = PagePath.MAIN_JSP;
    } else {
      request.setAttribute(RequestAttributeName.LOGIN_MSG, "incorrect login or pass");
      page = PagePath.INDEX_JSP;
    }
    return page;
  }
}
