package org.keycloak.quarkus.runtime.storage.database.jpa;

import org.hibernate.dialect.DatabaseVersion;
import org.hibernate.dialect.DmDialect;
import org.hibernate.dialect.DmOracleDialect;
import org.hibernate.dialect.SimpleDatabaseVersion;

public class MyDmDialect extends DmOracleDialect {

    @Override
    public DatabaseVersion getVersion() {
        return new SimpleDatabaseVersion(8,1);
    }
}
