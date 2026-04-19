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

import com.doublegsoft.jcommons.utils.Inflector;

/**
 * Specifies naming operations of naming convention for programming lanugages.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.0
 *
 * @version 1.0.0 - Initial creation on 01/29/2013. <br>
 * 1.1.0 - Added nameNamespace method on 02/19/2013. <br>
 */
public interface NamingConvention {

  /**
   * Names a namespace name with the given any.
   *
   * <p>
   * Accepted the any string patterns include:
   * <ul>
   * <li>Namespace</li>
   * <li>namespace</li>
   * <li>type space</li>
   * <li>name_space</li>
   * <li>name-space</li>
   * </ul>
   *
   * <p>
   * And the result will be different according to subclass implementations with differenct programming language:
   * <ul>
   * <li>Java: namespace</li>
   * <li>C#: Namespace</li>
   * </ul>
   *
   * @param any any string
   *
   * @return a namespace
   */
  String nameNamespace(String any);

  /**
   * Names a class type name with the given any.
   *
   * <p>
   * Accepted the any string patterns include:
   * <ul>
   * <li>TypeName</li>
   * <li>typeName</li>
   * <li>type name</li>
   * <li>type_name</li>
   * <li>type-name</li>
   * </ul>
   *
   * <p>
   * And the result will be different according to subclass implementations with differenct programming language:
   * <ul>
   * <li>Java: TypeName</li>
   * <li>C#: TypeName</li>
   * <li>Python: TypeName</li>
   * </ul>
   *
   * @param any any string
   *
   * @return a name as type name
   *
   * @throws IllegalArgumentException if cannot name it as type name with the given any.
   */
  String nameType(String any);

  /**
   * Names a variable name with the given any.
   *
   * <p>
   * Accepted the any string patterns include:
   * <ul>
   * <li>VariableName</li>
   * <li>variableName</li>
   * <li>variable name</li>
   * <li>variable_name</li>
   * <li>variable-name</li>
   * </ul>
   *
   * <p>
   * And the result will be different according to subclass implementations with differenct programming language:
   * <ul>
   * <li>Java: variableName</li>
   * <li>C#: VariableName</li>
   * <li>Python: variable_name</li>
   * </ul>
   *
   * @param any any string
   *
   * @return a name as variable name
   *
   * @throws IllegalArgumentException if cannot name it as variable name with the given any.
   */
  String nameVariable(String any);

  /**
   * Names a constant name with the given any.
   *
   * <p>
   * Accepted the any string patterns include:
   * <ul>
   * <li>ConstantName</li>
   * <li>constantName</li>
   * <li>constant name</li>
   * <li>constant_name</li>
   * <li>constant-name</li>
   * </ul>
   *
   * <p>
   * And the result will be different according to subclass implementations with differenct programming language:
   * <ul>
   * <li>Java: CONSTANT_NAME</li>
   * <li>C#: CONSTANT_NAME</li>
   * <li>Python: CONSTANT_NAME</li>
   * </ul>
   *
   * @param any any string
   *
   * @return a name as constant name
   *
   * @throws IllegalArgumentException if cannot name it as constant name with the given any.
   */
  String nameConstant(String any);

  /**
   * Names a method name with the given any.
   *
   * <p>
   * Accepted the any string patterns include:
   * <ul>
   * <li>MethodName</li>
   * <li>methodName</li>
   * <li>method name</li>
   * <li>method_name</li>
   * <li>method-name</li>
   * </ul>
   *
   * <p>
   * And the result will be different according to subclass implementations with differenct programming language:
   * <ul>
   * <li>Java: getMethodName</li>
   * <li>C#: getMethodName</li>
   * <li>Python: get_method_name</li>
   * </ul>
   *
   * @param action action string like get, set etc. maybe null or empty
   *
   * @param any any string
   *
   * @return a name as method name
   *
   * @throws IllegalArgumentException if cannot name it as method name with the given any.
   */
  String nameMethod(String action, String any);

  /**
   * Names a file name with the given any.
   *
   * <p>
   * Accepted the any string patterns include:
   * <ul>
   * <li>Filename</li>
   * <li>filename</li>
   * </ul>
   *
   * <p>
   * And the result will be different according to subclass implementations with differenct programming language:
   * <ul>
   * <li>Java: Object.java</li>
   * <li>C#: Object.cs</li>
   * <li>Python: object.py</li>
   * </ul>
   *
   * @param any any string
   *
   * @return a name as method name
   *
   * @throws IllegalArgumentException if cannot name it as method name with the given any.
   *
   * @since 2.0
   */
  String nameFile(String any);

  /**
   * Pluralizes the given word.
   *
   * @param word the word
   *
   * @return the pluralized word
   */
  default String pluralize(String word) {
    return Inflector.getInstance().pluralize(word);
  }

  /**
   * Singularizes the given word.
   *
   * @param word the word
   *
   * @return the singularized word
   */
  default String singularize(String word) {
    return Inflector.getInstance().singularize(word);
  }
}
