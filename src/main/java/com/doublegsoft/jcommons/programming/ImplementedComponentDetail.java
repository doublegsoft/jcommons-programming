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
 * It encapsulates the data which be used to locate a component detail with the name.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.2
 *
 * @version 1.0.0 - Initial creation on Apr 18, 2013. <br>
 * 1.1.0 - renamed to ImplementedComponentDetail on Apr 19, 2013. <br>
 */
public class ImplementedComponentDetail implements ComponentDetail {

  /**
   * detail name.
   */
  private final String name;

  /**
   * Creates an instance.
   *
   * @param name detail name
   */
  public ImplementedComponentDetail(final String name) {
    this.name = name;
  }

  /**
   * Gets the detail name.
   *
   * @return detail name
   */
  public final String getName() {
    return name;
  }

  /**
   * @see Object#toString()
   *
   * @return the name
   */
  @Override
  public String toString() {
    return getName();
  }

}
