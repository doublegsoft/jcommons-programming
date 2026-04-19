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
package com.doublegsoft.jcommons.programming.csharp;

import com.doublegsoft.jcommons.programming.NamingConvention;
import com.doublegsoft.jcommons.programming.NamingConventions;
import com.doublegsoft.jcommons.utils.Inflector;
import com.doublegsoft.jcommons.utils.Strings;

/**
 * {@link NamingConvention} implementation is for Java language.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.0
 *
 * @version 1.0.0 - Initial creation on 30/01/2013. <br>
 * 1.1.0 - Added nameNamespace method on 02/19/2013. <br>
 */
public class CSharpNamingConvention implements NamingConvention {

  private static final Inflector INFLECTOR = new Inflector();

  /**
   * {@inheritDoc}
   */
  @Override
  public String nameNamespace(String any) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(any);
    for (String s : ss) {
      retVal.append(s.substring(0, 1).toUpperCase());
      retVal.append(s.substring(1).toLowerCase());
    }
    return retVal.toString();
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
    return nameType(any);
  }
}
