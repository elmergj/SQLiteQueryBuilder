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

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class Finder implements QueryBuilder {

    private final Table table;
    private final List<String> selectedColumns = new ArrayList<>();
    private final List<String> values = new ArrayList<>();
    private String whereClause = "";


    public Finder(Table table) {
        this.table = table;
    }

    @Override
    public String getTableName() {
        return table.tableName();
    }


    @Override
    public String formatQuery() {
        return buildQuery() + ";";
    }


    @Override
    public String buildQuery() {
        StringBuilder query = new StringBuilder("SELECT ");

        if (selectedColumns.isEmpty()) {
            query.append("*");
        } else {
            StringJoiner joiner = new StringJoiner(", ");
            for (String col : selectedColumns) {
                joiner.add(col);
            }
            query.append(joiner.toString());
        }

        query.append(" FROM ").append(table.tableName());

        if (!whereClause.isEmpty()) {
            query.append(" WHERE ").append(whereClause);
        }

        return query.toString();
    }

    @Override
    public String getOperationType() {
        return "";
    }

    //Methods
    public Finder find(List<String> columns, List<String> values) {
//        this.columns.addAll(columns);
        return this;
    }

    public Finder findAll(){
//        columns.add("*");

        return this;
    }

    // Fluent method to specify columns to select
    public Finder select(String... columns) {
        selectedColumns.clear();  // Optional: clear if you want to overwrite
        for (String col : columns) {
            selectedColumns.add(col);
        }
        return this;
    }

    // Optional: select all
    public Finder selectAll() {
        selectedColumns.clear();
        return this;
    }

    // Fluent method to define WHERE clause
    public Finder where(String condition) {
        this.whereClause = condition;
        return this;
    }

}
