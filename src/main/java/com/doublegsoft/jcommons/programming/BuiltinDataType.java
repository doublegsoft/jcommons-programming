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

/**
 * Defines all builtin data types for different programming language like java, c#, sql, xml etc.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.1
 *
 * @version 1.0.0 - initial creation on Feb 25, 2013. <br>
 */
public enum BuiltinDataType {

  LONG,
  INTEGER,
  DATE,
  TIME,
  DATETIME,
  STRING,
  DECIMAL,
  DOUBLE,
  FLOAT,
  IMAGE,
  TEXT;

  /**
   * Gets {@link BuiltinDataType} instance with the given type.
   *
   * @param type any type string
   *
   * @return found {@link BuiltinDataType} instance
   *
   * @throws NullPointerException if the given type is null
   *
   * @throws IllegalArgumentException if the given type is not matching to type keys
   */
  public static BuiltinDataType getBuiltinDataType(final String type) {
    if (type == null) {
      throw new NullPointerException("the given type is null");
    }
    String which = type.toLowerCase().trim();
    switch (which) {
      case "long":
        return LONG;
      case "integer":
      case "int":
        return INTEGER;
      case "date":
        return DATE;
      case "time":
        return TIME;
      case "datetime":
        return DATETIME;
      case "double":
        return DOUBLE;
      case "float":
        return FLOAT;
      case "image":
        return IMAGE;
      case "text":
        return TEXT;
      case "decimal":
        return DECIMAL;
      case "string":
        return STRING;
      default:
        throw new IllegalArgumentException("the given type [" + type + "] is not supported.");
    }
  }

}
