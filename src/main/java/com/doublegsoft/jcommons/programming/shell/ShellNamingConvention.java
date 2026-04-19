package com.doublegsoft.jcommons.programming.shell;

import com.doublegsoft.jcommons.programming.NamingConvention;

public class ShellNamingConvention implements NamingConvention {

  @Override
  public String nameNamespace(String any) {
    return any;
  }

  @Override
  public String nameType(String any) {
    return any;
  }

  @Override
  public String nameVariable(String any) {
    return any;
  }

  @Override
  public String nameConstant(String any) {
    return any.toUpperCase();
  }

  @Override
  public String nameMethod(String action, String any) {
    return action + "_" + any;
  }

  @Override
  public String nameFile(String any) {
    return any;
  }
}
