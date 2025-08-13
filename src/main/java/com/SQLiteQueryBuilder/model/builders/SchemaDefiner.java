/*
 * Copyright 2025 elmergj
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.SQLiteQueryBuilder.model.builders;

import com.SQLiteQueryBuilder.model.core.Table;
import com.SQLiteQueryBuilder.utils.SQLDialect;

public class SchemaDefiner implements QueryBuilder {

    //Table Level Clauses/Constraints
    private final String tableName;
    private boolean notExists = false;

    public SchemaDefiner(String tableName) {
        this.tableName = tableName;
    }

    @Override
    public String getTableName() {
        return "";
    }

    @Override
    public String formatQuery() {
        return "";
    }

    @Override
    public String buildQuery() {
        return "";
    }

    @Override
    public String getOperationType() {
        return "";
    }

    //Methods
    public SchemaDefiner notExist() {
        this.notExists = true; {
            return this;
        }
    }

    public Table addColumn(String columnName, SQLDialect.DataType dataType, boolean primaryKey, boolean notNull, boolean unique) {
        return null;
    }

    public Table defineSchema(){
        return null;
    }
}
