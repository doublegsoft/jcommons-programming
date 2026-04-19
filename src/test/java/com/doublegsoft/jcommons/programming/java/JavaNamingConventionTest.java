/*
 * jcommons-programming
 *
 * Copyright (C) 2011-? doublegsoft
 *
 * jcommons-dao is a open source software. Permission is hereby granted, free
 * of charge, to any person obtaining a copy of this software and associated
 * documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software,
 * and to permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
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
package com.doublegsoft.jcommons.programming.java;

import org.junit.Test;
import com.doublegsoft.jcommons.programming.Language;
import com.doublegsoft.jcommons.programming.NamingConvention;
import com.doublegsoft.jcommons.programming.NamingConventions;

import junit.framework.Assert;

/**
 * Tests {@link JavaNamingConvention}.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.0
 *
 * @version 1.0.0 - Initial creation on 30/01/2013. <br/>
 */
public class JavaNamingConventionTest {

  @Test
  public void shouldNameThose() {
    NamingConvention java = NamingConventions.get(Language.JAVA);

    Assert.assertEquals("ClassTypeName", java.nameType("classTypeName"));
    Assert.assertEquals("ClassTypeName", java.nameType("class Type Name"));
    Assert.assertEquals("ClassTypeName", java.nameType("class-type-name"));
    Assert.assertEquals("ClassTypeName", java.nameType("class_Type_Name"));
    Assert.assertEquals("ClassTypeName", java.nameType("class.Type.Name"));

    Assert.assertEquals("ClassSqlType", java.nameType("classSQLType"));
    Assert.assertEquals("ClassSqlType", java.nameType("class SQL Type"));
    Assert.assertEquals("ClassSqlType", java.nameType("class-SQL-type"));
    Assert.assertEquals("ClassSqlType", java.nameType("class_SQL_Type"));
    Assert.assertEquals("ClassSqlType", java.nameType("class.SQL.Type"));

    Assert.assertEquals("ClassTypeSql", java.nameType("classTypeSQL"));
    Assert.assertEquals("ClassTypeSql", java.nameType("class Type SQL"));
    Assert.assertEquals("ClassTypeSql", java.nameType("class-Type-SQL"));
    Assert.assertEquals("ClassTypeSql", java.nameType("class_Type_SQL"));
    Assert.assertEquals("ClassTypeSql", java.nameType("class.Type.SQL"));
    Assert.assertEquals("ClassTypeSql", java.nameType("class.Type.SQL."));
    Assert.assertEquals("ClassTypeSql", java.nameType("class.Type..SQL."));

    Assert.assertEquals("classTypeSql", java.nameVariable("classTypeSQL"));
    Assert.assertEquals("classTypeSql", java.nameVariable("class Type SQL"));
    Assert.assertEquals("classTypeSql", java.nameVariable("class-Type-SQL"));
    Assert.assertEquals("classTypeSql", java.nameVariable("class_Type_SQL"));
    Assert.assertEquals("classTypeSql", java.nameVariable("class.Type.SQL"));
    Assert.assertEquals("classTypeSql", java.nameVariable("class.Type.SQL."));
    Assert.assertEquals("classTypeSql", java.nameVariable("class.Type..SQL."));

    Assert.assertEquals("CLASS_SQL_TYPE", java.nameConstant("classSQLType"));
    Assert.assertEquals("CLASS_SQL_TYPE", java.nameConstant("ClassSQLType"));
    Assert.assertEquals("CLASS_SQL_TYPE", java.nameConstant("class SQL Type"));
    Assert.assertEquals("CLASS_SQL_TYPE", java.nameConstant("class-SQL-type"));
    Assert.assertEquals("CLASS_SQL_TYPE", java.nameConstant("class_SQL_Type"));
    Assert.assertEquals("CLASS_SQL_TYPE", java.nameConstant("class.SQL.Type"));

    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("classTypeSQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("ClassTypeSQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("class Type SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("class-Type-SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("class_Type_SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("class.Type.SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("class.Type.SQL."));
    Assert.assertEquals("CLASS_TYPE_SQL", java.nameConstant("class.Type..SQL."));
  }

}
