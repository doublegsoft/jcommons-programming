package com.doublegsoft.jcommons.programming.rust;

import com.doublegsoft.jcommons.programming.NamingConvention;
import com.doublegsoft.jcommons.programming.NamingConventions;
import com.doublegsoft.jcommons.utils.Inflector;
import com.doublegsoft.jcommons.utils.Strings;

public class RustNamingConvention implements NamingConvention {

  private static final Inflector INFLECTOR = new Inflector();

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameNamespace(String any) {
    return NamingConventions.snakeCase(any);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameConstant(String any) {
    return NamingConventions.snakeCase(any).toUpperCase();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameMethod(String action, String any) {
    return NamingConventions.snakeCase(any);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameType(String any) {
    return nameType(any, false);
  }

  public String nameType(String any, boolean plural) {
    return NamingConventions.pascalCase(any);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameVariable(String any) {
    return nameVariable(any, false);
  }

  public String nameVariable(String any, boolean plural) {
    return NamingConventions.snakeCase(any);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameFile(String any) {
    return nameNamespace(any);
  }

}