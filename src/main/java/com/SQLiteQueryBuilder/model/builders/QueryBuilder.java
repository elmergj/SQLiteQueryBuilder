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

/**
 * Interface that defines the contract to build SQL queries.
 * <p>
 * All implementations must provide methods to get the target table, build and format the query, as well as provide methods to
 * objective table, constructing and formatting the query, as well as providing
 * relevant metadata about the SQL operation.
 * <p>
 * This interface is the common basis for CRUD classes that generate * dynamic and parameterized queries.
 * Dynamic and parameterized queries.
 *
 * @author Elmer Gonzalez Єℊ⮞
 * @version 1.0
 */

public interface QueryBuilder {

    /**
     * Gets the name of the table on which the query will be performed.
     *
     * @return the name of the target table.
     */
    public String getTableName();

    /**
     * Builds and returns a formatted, readable version of the SQL query, ideal for debugging or logging
     * of the SQL query,
     * ideal for debugging or logging.
     *
     * @return the SQL query formatted as {@code String}.
     */
    public String formatQuery();

    /**
     * Builds and returns the complete SQL query ready to be executed against the database
     * to be executed against the database.
     *
     * @return the SQL query as {@code String}.
     */
    public String buildQuery();

    /**
     * Gets the type of SQL operation that this query represents.
     * For example, SELECT, INSERT, UPDATE, DELETE.
     *
     * @return a string indicating the type of SQL operation.
     */
    public String getOperationType();
}
