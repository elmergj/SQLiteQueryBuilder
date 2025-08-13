package com.SQLiteQueryBuilder.model.builders;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.SQLiteQueryBuilder.model.core.Table;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WriterTest {

    private Writer writer;

    @BeforeEach
    void init() {
        Table table = new Table("Users");
        writer = new Writer(table);
    }

    @Test
    void testGetTableName() {
        String result = writer.getTableName();
        assertEquals("Users", result);
    }

    @Test
    void testFormatQuery() {
        String result = writer.formatQuery();
        assertEquals("", result);
    }

    @Test
    void testBuildQuery() {
        String result = writer.buildQuery();
        assertEquals("", result);
    }

    @Test
    void testGetOperationType() {
        String result = writer.getOperationType();
        assertEquals("", result);
    }
}

