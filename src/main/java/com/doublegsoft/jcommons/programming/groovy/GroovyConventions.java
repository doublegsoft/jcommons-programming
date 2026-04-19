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
package com.doublegsoft.jcommons.programming.groovy;

import com.doublegsoft.jcommons.programming.java.*;
import com.doublegsoft.jcommons.lang.StringHolder;
import com.doublegsoft.jcommons.utils.Inflector;

/**
 * Delegates all conventions for java programming language.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 2.0
 */
public class GroovyConventions {

  private static final GroovyNamingConvention NAMING = new GroovyNamingConvention();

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
