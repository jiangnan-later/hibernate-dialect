package com.xugu.dialect;

import org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorLegacyImpl;


import java.sql.ResultSet;
import java.sql.SQLException;

public class SequenceInformationExtractorXuguDatabaseImpl extends SequenceInformationExtractorLegacyImpl {
    /**
     * Singleton access
     */
    public static final SequenceInformationExtractorXuguDatabaseImpl INSTANCE = new SequenceInformationExtractorXuguDatabaseImpl();



    @Override
    protected String sequenceCatalogColumn() {
        return null;
    }

    @Override
    protected String sequenceSchemaColumn() {
        return null;
    }

    @Override
    protected String sequenceStartValueColumn() {
        return null;
    }

    @Override
    protected String sequenceMinValueColumn() {
        return "MIN_VAL";
    }

    @Override
    protected String sequenceMaxValueColumn() {
        return "MAX_VAL";
    }


    @Override
    protected Number resultSetIncrementValue(ResultSet resultSet) throws SQLException {
        return resultSet.getBigDecimal( sequenceIncrementColumn() );
    }

    @Override
    protected Number resultSetMinValue(ResultSet resultSet) throws SQLException {
        return resultSet.getBigDecimal( sequenceMinValueColumn() );
    }

    @Override
    protected Number resultSetMaxValue(ResultSet resultSet) throws SQLException {
        return resultSet.getBigDecimal( sequenceMaxValueColumn() );
    }

    @Override
    protected String sequenceIncrementColumn() {
        return "STEP_VAL";
    }

}
