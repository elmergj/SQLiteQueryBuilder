package com.SQLiteQueryBuilder.model.builders;
import com.SQLiteQueryBuilder.model.core.Table;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


public class FinderTest {

    @Test
    void testPrint() {
        Table usersTable = new Table("Users");
        Finder finder = new Finder(usersTable);

        assertEquals("Users", finder.getTableName());
    }
}
