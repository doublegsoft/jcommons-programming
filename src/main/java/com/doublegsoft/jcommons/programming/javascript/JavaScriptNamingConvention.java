/*
 * jcommons-programming
 *
 * Copyright (C) 2011-? doublegsoft
 *
 * jcommons-programming is a open source software. Permission is hereby granted, 
 * free of charge, to any person obtaining a copy of this software and 
 * associated documentation files (the "Software"), to deal in the Software 
 * without restriction, including without limitation the rights to use, copy, 
 * modify, merge, publish, distribute, sublicense, and/or sell copies of the 
 * Software, and to permit persons to whom the Software is furnished to do so, 
 * subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.doublegsoft.jcommons.programming.javascript;

import com.doublegsoft.jcommons.programming.NamingConvention;
import com.doublegsoft.jcommons.programming.NamingConventions;
import com.doublegsoft.jcommons.utils.Strings;

/**
 * {@link NamingConvention} implementation is for JavaScript language.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.4
 *
 * @version 1.0.0 - Initial creation on 23/08/2017. <br>
 */
public class JavaScriptNamingConvention implements NamingConvention {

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
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(any);
    for (String str : ss) {
      if (Strings.areAllUpperCases(str)) {
        str = str.toLowerCase();
      }
      retVal.append(Strings.capitalize(str));
    }
    return retVal.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameVariable(String any) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(any);
    for (String str : ss) {
      if (Strings.areAllUpperCases(str)) {
        str = str.toLowerCase();
      }
      if (retVal.length() == 0) {
        retVal.append(Strings.decapitalize(str));
      } else {
        retVal.append(Strings.capitalize(str));
      }
    }
    return retVal.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameFile(String any) {
    return any.toLowerCase().replaceAll("_", "-");
  }
}
