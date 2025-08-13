package com.SQLiteQueryBuilder.model.builders;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.SQLiteQueryBuilder.model.core.Table;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RemoverTest {

    private Remover remover;

    @BeforeEach
    void init() {
        Table table = new Table("Users");
        remover = new Remover(table);
    }

    @Test
    void testGetTableName() {
        String result = remover.getTableName();
        assertEquals("Users", result);
    }

    @Test
    void testFormatQuery() {
        String result = remover.formatQuery();
        assertEquals("", result);
    }

    @Test
    void testBuildQuery() {
        String result = remover.buildQuery();
        assertEquals("", result);
    }

    @Test
    void testGetOperationType() {
        String result = remover.getOperationType();
        assertEquals("", result);
    }
}
