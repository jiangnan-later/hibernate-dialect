package com.xugu.dialect.identity;

import org.hibernate.dialect.identity.IdentityColumnSupportImpl;

public class XuguIdentityColumnSupport extends IdentityColumnSupportImpl {

    public static final XuguIdentityColumnSupport INSTANCE = new XuguIdentityColumnSupport();

    @Override
    public boolean supportsIdentityColumns() {
        return true;
    }
    @Override
    public String getIdentitySelectString(String table, String column, int type) {
        return "select last_insert_id()";
    }

    @Override
    public String getIdentityColumnString(int type) {
        return "identity(1,1)";
    }
}
