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

package com.SQLiteQueryBuilder.utils;

import java.util.Objects;

public final class SQLDialect {

    private SQLDialect() {}

    public interface Operator {
        /**
         * @return s
         */
        String getOperator();
    }

    public enum Logical implements Operator {
        AND, OR, NOT;

        @Override
        public String getOperator() {
            return name();
        }

        @Override
        public String toString() {
            return getOperator();
        }
    }

    public enum Comparison implements Operator {
        GREATER_THAN(">"),
        LESS_THAN("<"),
        EQUAL("="),
        NOT_EQUAL("<>"),
        GREATER_THAN_OR_EQUAL(">="),
        LESS_THAN_OR_EQUAL("<=");

        private final String symbol;

        Comparison(String symbol) {
            this.symbol = symbol ;
        };

        @Override
        public String getOperator() {
            return symbol;
        }

        @Override
        public String toString() {
            return getOperator();
        }
    }

    public enum DataType {
        INTEGER, NUMERIC, TEXT, REAL, BLOB;
    }

    public enum Delimiter {
        SINGLE_QUOTE("'", "'"),
        DOUBLE_QUOTE("\"", "\""),
        SQUARE_BRACKET("[", "]"),
        PARENTHESES("(", ")"),
        BRACES("{", "}");

        private final String left;
        private final String right;

        Delimiter(String left, String right) {
            this.left = left;
            this.right = right;
        }

        public String enclose(String content) {
            return left + content + right;
        }
    }

    public static  String enclose(String queryElement, Delimiter delimiter) {
        return Objects.requireNonNull(delimiter).enclose(queryElement);
    }
}

