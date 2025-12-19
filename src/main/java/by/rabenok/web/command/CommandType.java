package by.rabenok.web.command;

import by.rabenok.web.command.impl.AddUserCommand;
import by.rabenok.web.command.impl.DefaultCommand;
import by.rabenok.web.command.impl.LoginCommand;
import by.rabenok.web.command.impl.LogoutCommand;

public enum CommandType {
  ADD_USER(new AddUserCommand()),
  LOGIN(new LoginCommand()),
  LOGOUT(new LogoutCommand()),
  DEFAULT(new DefaultCommand());

  Command command;

  CommandType(Command command) {
    this.command = command;
  }

  public static Command define(String commandStr) {//проверить приходящую строку
    // на null, пустоту или неправильную строку -то возвращать defaultCommand
    CommandType current = CommandType.valueOf(commandStr.toUpperCase());
    return current.command;
  }
}
