package com.SQLiteQueryBuilder.model.builders;

import com.SQLiteQueryBuilder.model.core.Table;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UpdaterTest {

    private Updater updater;

    @BeforeEach
    void init(){
        Table table = new Table("Users");
        updater = new Updater(table);
    }

    @Test
    void testGetTableName() {
        String result = updater.getTableName();
        assertEquals("Users", result);
    }

    @Test
    void testFormatQuery() {
        String result = updater.formatQuery();
        assertEquals("", result);
    }

    @Test
    void testBuildQuery() {
        String result = updater.buildQuery();
        assertEquals("", result);
    }

    @Test
    void testGetOperationType() {
        String result = updater.getOperationType();
        assertEquals("", result);
    }
}

