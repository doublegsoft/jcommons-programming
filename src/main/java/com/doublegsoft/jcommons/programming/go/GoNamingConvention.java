package com.doublegsoft.jcommons.programming.go;

import com.doublegsoft.jcommons.programming.NamingConvention;
import com.doublegsoft.jcommons.programming.NamingConventions;
import com.doublegsoft.jcommons.utils.Inflector;
import com.doublegsoft.jcommons.utils.Strings;

public class GoNamingConvention implements NamingConvention {

  private static final Inflector INFLECTOR = new Inflector();

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameNamespace(String any) {
    return nameType(any).toLowerCase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameConstant(String any) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(any);
    for (String str : ss) {
      if (retVal.length() > 0) {
        retVal.append("_");
      }
      retVal.append(str.toUpperCase());
    }
    return retVal.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameMethod(String action, String any) {
    StringBuilder retVal = new StringBuilder();
    if (!Strings.isEmpty(action)) {
      retVal.append(Strings.decapitalize(action));
    }
    String[] ss = NamingConventions.split(any);
    for (String str : ss) {
      if (retVal.length() > 0) {
        retVal.append(Strings.capitalize(str));
      } else {
        retVal.append(Strings.decapitalize(str));
      }
    }
    return retVal.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameType(String any) {
    return nameType(any, false);
  }

  public String nameType(String any, boolean plural) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(any);
    int index = 0;
    for (String str : ss) {
      if (Strings.areAllUpperCases(str)) {
        str = str.toLowerCase();
      }
      if (index == ss.length - 1) {
        if (plural) {
          str = INFLECTOR.pluralize(str);
        }
      }
      retVal.append(Strings.capitalize(str));
      index++;
    }
    return retVal.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameVariable(String any) {
    return nameVariable(any, false);
  }

  public String nameVariable(String any, boolean plural) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(any);
    int index = 0;
    for (String str : ss) {
      if (Strings.areAllUpperCases(str)) {
        str = str.toLowerCase();
      }
      if (index == ss.length - 1) {
        if (plural) {
          str = INFLECTOR.pluralize(str);
        }
      }
      if (retVal.length() == 0) {
        retVal.append(Strings.decapitalize(str));
      } else {
        retVal.append(Strings.capitalize(str));
      }
      index++;
    }
    return retVal.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameFile(String any) {
    return nameNamespace(any);
  }

}
