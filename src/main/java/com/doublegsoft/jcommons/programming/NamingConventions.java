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
package com.doublegsoft.jcommons.programming;

import com.doublegsoft.jcommons.programming.c.CNamingConvention;
import com.doublegsoft.jcommons.programming.cpp.CppNamingConvention;
import java.util.ArrayList;
import java.util.List;

import com.doublegsoft.jcommons.programming.go.GoNamingConvention;
import com.doublegsoft.jcommons.programming.java.JavaNamingConvention;
import com.doublegsoft.jcommons.programming.javascript.JavaScriptNamingConvention;
import com.doublegsoft.jcommons.programming.objc.ObjcNamingConvention;
import com.doublegsoft.jcommons.programming.pascal.PascalNamingConvention;
import com.doublegsoft.jcommons.programming.ruby.RubyNamingConvention;
import com.doublegsoft.jcommons.programming.rust.RustNamingConvention;
import com.doublegsoft.jcommons.programming.sql.SQLNamingConvention;
import com.doublegsoft.jcommons.programming.typescript.TypeScriptNamingConvention;
import com.doublegsoft.jcommons.programming.xml.XMLNamingConvention;
import com.doublegsoft.jcommons.utils.Inflector;
import com.doublegsoft.jcommons.utils.Strings;

/**
 * The utility class provides API to get {@link NamingConvention} instance and split user-input name.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.0
 *
 * @version 1.0.0 - Initial creation on 01/29/2013.
 */
public class NamingConventions {

  public static String snakeCase(String name) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(name);
    for (String str : ss) {
      if (retVal.length() > 0) {
        retVal.append("_");
      }
      retVal.append(str.toLowerCase());
    }
    return retVal.toString();
  }

  public static String pascalCase(String name) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(name);
    int index = 0;
    for (String str : ss) {
      if (Strings.areAllUpperCases(str)) {
        str = str.toLowerCase();
      }
      retVal.append(Strings.capitalize(str));
      index++;
    }
    return retVal.toString();
  }

  public static String camelCase(String name) {
    StringBuilder retVal = new StringBuilder();
    String[] ss = NamingConventions.split(name);
    int index = 0;
    for (String str : ss) {
      if (Strings.areAllUpperCases(str)) {
        str = str.toLowerCase();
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
   * Gets {@link NamingConvention} instance with {@link Language}.
   *
   * @param language {@link Language} object
   *
   * @return corresponding {@link NamingConvention} instance
   *
   * @throws NullPointerException if the given language is null
   *
   * @throws IllegalArgumentException if the given language is not supported
   */
  public static NamingConvention get(Language language) {
    if (language == null) {
      throw new NullPointerException("the given language is null");
    }
    return get(language.name().toLowerCase());
  }

  public static NamingConvention get(String language) {
    if (language == null) {
      throw new NullPointerException("the given language is null");
    }
    switch (language) {
      case "java":
        return new JavaNamingConvention();
      case "sql":
        return new SQLNamingConvention();
      case "xml":
        return new XMLNamingConvention();
      case "ts":
      case "typescript":
        return new TypeScriptNamingConvention();
      case "js":
      case "javascript":
      case "json":
        return new JavaScriptNamingConvention();
      case "rb":
      case "ruby":
        return new RubyNamingConvention();
      case "c":
      case "h":
        return new CNamingConvention();
      case "cpp":
      case "hpp":
        return new CppNamingConvention();
      case "objc":
        return new ObjcNamingConvention();
      case "pascal":
      case "delphi":
        return new PascalNamingConvention();
      case "go":
        return new GoNamingConvention();
      case "rust":
        return new RustNamingConvention();
      default:
    }
    throw new IllegalArgumentException(language + " naming convention is not supported.");
  }

  /**
   * Splits the given str to multiple strings with a specified regular expression.
   *
   * @param str a string to be splitted
   *
   * @return splitted strings
   *
   * @throws IllegalArgumentException if the given str is null or empty
   */
  public static String[] split(String str) {
    if (str == null || str.trim().length() == 0) {
      throw new IllegalArgumentException("the given str is null or empty");
    }
    List<String> retVal = new ArrayList<>();
    String[] ss = str.split(" |_|\\-|\\.|/");
    for (String s : ss) {
      if (s.trim().length() > 0) {
        retVal.addAll(splitPhrase(s.trim()));
      }
    }
    return retVal.toArray(new String[retVal.size()]);
  }

  private static List<String> splitPhrase(String str) {
    List<String> retVal = new ArrayList<>();
    StringBuilder sb = new StringBuilder();
    char[] chars = str.toCharArray();
    char curr, next;
    boolean upper;
    for (int i = 0; i < chars.length; i++) {
      curr = chars[i];
      if (i < chars.length - 1) {
        next = chars[i + 1];
      } else {
        next = 0;
      }
      if (sb.length() > 0 && i != chars.length - 1) {
        upper = Character.isUpperCase(curr);
        if (upper && !Character.isUpperCase(next)) {
          retVal.add(sb.toString());
          sb = new StringBuilder();
        } else if (!upper && Character.isUpperCase(next)) {
          sb.append(curr);
          retVal.add(sb.toString());
          sb = new StringBuilder();
          continue;
        }
      }
      sb.append(curr);
    }
    if (sb.length() > 0) {
      retVal.add(sb.toString());
    }
    return retVal;
  }

}
