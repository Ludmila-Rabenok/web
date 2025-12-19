package by.rabenok.web.command.impl;

import by.rabenok.web.command.Command;
import by.rabenok.web.controller.constant.PagePath;
import jakarta.servlet.http.HttpServletRequest;

public class DefaultCommand implements Command {

  @Override
  public String execute(HttpServletRequest request) {
    return PagePath.INDEX_JSP;
  }
}
