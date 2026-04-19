package com.doublegsoft.jcommons.programming.shell;

import com.doublegsoft.jcommons.lang.StringHolder;
import com.doublegsoft.jcommons.programming.sql.SQLNamingConvention;

public class ShellConventions {

  private static final ShellNamingConvention NAMING = new ShellNamingConvention();

  public String nameNamespace(String any) {
    return NAMING.nameNamespace(any);
  }

  public String nameConstant(String any) {
    return NAMING.nameConstant(any);
  }

  public String nameMethod(String action, String any) {
    return NAMING.nameMethod(action, any);
  }

  public String nameType(String any) {
    return NAMING.nameType(any);
  }

  public String nameVariable(String any) {
    return NAMING.nameVariable(any);
  }

  public String nameFile(String any) {
    return NAMING.nameFile(any);
  }

  public String license(String license) {
    StringHolder retVal = new StringHolder();
    String[] lines = license.split("\\r\\n|\\n|\\r");
    retVal.append("##").linefeed();
    for (String line : lines) {
      retVal.append("## ").append(line).linefeed();
    }
    retVal.append("##");
    return retVal.toString();
  }

}
