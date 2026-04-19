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
package com.doublegsoft.jcommons.programming.pascal;

import com.doublegsoft.jcommons.programming.objc.*;
import org.junit.Test;
import com.doublegsoft.jcommons.programming.Language;
import com.doublegsoft.jcommons.programming.NamingConvention;
import com.doublegsoft.jcommons.programming.NamingConventions;

import junit.framework.Assert;

/**
 * Tests {@link ObjcNamingConvention}.
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 *
 * @since 1.0
 *
 * @version 1.0.0 - Initial creation on 30/01/2013. <br/>
 */
public class PascalNamingConventionTest {

  @Test
  public void shouldNameThose() {
    NamingConvention pascal = NamingConventions.get(Language.PASCAL);

    Assert.assertEquals("ClassTypeName", pascal.nameType("classTypeName"));
    Assert.assertEquals("ClassTypeName", pascal.nameType("class Type Name"));
    Assert.assertEquals("ClassTypeName", pascal.nameType("class-type-name"));
    Assert.assertEquals("ClassTypeName", pascal.nameType("class_Type_Name"));
    Assert.assertEquals("ClassTypeName", pascal.nameType("class.Type.Name"));

    Assert.assertEquals("ClassSqlType", pascal.nameType("classSQLType"));
    Assert.assertEquals("ClassSqlType", pascal.nameType("class SQL Type"));
    Assert.assertEquals("ClassSqlType", pascal.nameType("class-SQL-type"));
    Assert.assertEquals("ClassSqlType", pascal.nameType("class_SQL_Type"));
    Assert.assertEquals("ClassSqlType", pascal.nameType("class.SQL.Type"));

    Assert.assertEquals("ClassTypeSql", pascal.nameType("classTypeSQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameType("class Type SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameType("class-Type-SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameType("class_Type_SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameType("class.Type.SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameType("class.Type.SQL."));
    Assert.assertEquals("ClassTypeSql", pascal.nameType("class.Type..SQL."));

    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("classTypeSQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("class Type SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("class-Type-SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("class_Type_SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("class.Type.SQL"));
    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("class.Type.SQL."));
    Assert.assertEquals("ClassTypeSql", pascal.nameVariable("class.Type..SQL."));

    Assert.assertEquals("CLASS_SQL_TYPE", pascal.nameConstant("classSQLType"));
    Assert.assertEquals("CLASS_SQL_TYPE", pascal.nameConstant("ClassSQLType"));
    Assert.assertEquals("CLASS_SQL_TYPE", pascal.nameConstant("class SQL Type"));
    Assert.assertEquals("CLASS_SQL_TYPE", pascal.nameConstant("class-SQL-type"));
    Assert.assertEquals("CLASS_SQL_TYPE", pascal.nameConstant("class_SQL_Type"));
    Assert.assertEquals("CLASS_SQL_TYPE", pascal.nameConstant("class.SQL.Type"));

    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("classTypeSQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("ClassTypeSQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("class Type SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("class-Type-SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("class_Type_SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("class.Type.SQL"));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("class.Type.SQL."));
    Assert.assertEquals("CLASS_TYPE_SQL", pascal.nameConstant("class.Type..SQL."));
    
    System.out.println(new PascalConventions().license("hello world\n\nthis is a license"));
  }

}
