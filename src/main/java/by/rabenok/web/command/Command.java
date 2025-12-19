package by.rabenok.web.command;

import by.rabenok.web.exception.ServiceException;
import jakarta.servlet.http.HttpServletRequest;

public interface Command {
  String execute(HttpServletRequest request) throws ServiceException;
//  default  void refresh(){}
}
