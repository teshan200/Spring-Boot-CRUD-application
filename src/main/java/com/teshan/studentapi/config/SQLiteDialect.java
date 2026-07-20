package com.teshan.studentapi.config;

import org.hibernate.dialect.Dialect;
import org.hibernate.dialect.identity.IdentityColumnSupport;

import java.sql.Types;

/**
 * Hibernate 5 dialect for SQLite.
 * Written inline to avoid third-party dialect libraries that bundle incorrectly.
 */
public class SQLiteDialect extends Dialect {

    public SQLiteDialect() {
        super();
        registerColumnType(Types.BIT,       "integer");
        registerColumnType(Types.TINYINT,   "tinyint");
        registerColumnType(Types.SMALLINT,  "smallint");
        registerColumnType(Types.INTEGER,   "integer");
        registerColumnType(Types.BIGINT,    "integer");
        registerColumnType(Types.FLOAT,     "real");
        registerColumnType(Types.REAL,      "real");
        registerColumnType(Types.DOUBLE,    "real");
        registerColumnType(Types.NUMERIC,   "numeric");
        registerColumnType(Types.DECIMAL,   "numeric");
        registerColumnType(Types.CHAR,      "nvarchar");
        registerColumnType(Types.VARCHAR,   "nvarchar");
        registerColumnType(Types.LONGVARCHAR,"text");
        registerColumnType(Types.DATE,      "date");
        registerColumnType(Types.TIME,      "time");
        registerColumnType(Types.TIMESTAMP, "datetime");
        registerColumnType(Types.BOOLEAN,   "integer");
        registerColumnType(Types.BLOB,      "blob");
    }

    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return new SQLiteIdentityColumnSupport();
    }

    @Override
    public boolean hasAlterTable() {
        return false;
    }

    @Override
    public boolean dropConstraints() {
        return false;
    }

    @Override
    public String getDropForeignKeyString() {
        return "";
    }

    @Override
    public String getAddForeignKeyConstraintString(
            String constraintName, String[] foreignKey,
            String referencedTable, String[] primaryKey,
            boolean referencesPrimaryKey) {
        return "";
    }

    @Override
    public String getAddPrimaryKeyConstraintString(String constraintName) {
        return "";
    }

    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return true;
    }

    @Override
    public boolean supportsCascadeDelete() {
        return false;
    }
}
