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
 * TODO
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.1
 *
 * @version 1.0.0 - initial creation on Mar 7, 2013. <br>
 */
public interface ThirdPartyAPI extends API {

  /**
   * Invokes it to write code using third-party API.
   *
   * <p>
   * if method is "new", will generete initialization method like:    <code>
     * new AnyObject();
   * </code> or    <code>
     * SingleObject.getInstance();
   * </code>
   * </p>
   *
   * @param var variable name or class name
   *
   * @param method method name
   *
   * @param params parameters applied in the method
   *
   * @return statement or block code
   */
  String invoke(String var, String method, String... params);

}
