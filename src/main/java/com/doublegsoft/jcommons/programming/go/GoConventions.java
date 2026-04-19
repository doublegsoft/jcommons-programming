package com.doublegsoft.jcommons.programming.go;

import com.doublegsoft.jcommons.lang.StringHolder;

public class GoConventions {

  private static final GoNamingConvention NAMING = new GoNamingConvention();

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

  public String nameType(String any, boolean plural) {
    return NAMING.nameType(any, plural);
  }

  public String nameVariable(String any) {
    return nameVariable(any, false);
  }

  public String nameVariable(String any, boolean plural) {
    return NAMING.nameVariable(any, plural);
  }

  public String nameFile(String any) {
    return NAMING.nameFile(any);
  }

  public String license(String license) {
    StringHolder retVal = new StringHolder();
    String[] lines = license.split("\\r\\n|\\n|\\r");
    retVal.append("/*").linefeed();
    for (String line : lines) {
      retVal.append(" * ").append(line).linefeed();
    }
    retVal.append(" */");
    return retVal.toString();
  }

}
