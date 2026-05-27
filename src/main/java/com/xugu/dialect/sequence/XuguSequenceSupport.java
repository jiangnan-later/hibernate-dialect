package com.xugu.dialect.sequence;

import org.hibernate.dialect.sequence.NextvalSequenceSupport;
import org.hibernate.dialect.sequence.SequenceSupport;


public class XuguSequenceSupport extends NextvalSequenceSupport {

    public static final SequenceSupport INSTANCE = new XuguSequenceSupport();

    @Override
    public String getFromDual() {
        return " from dual";
    }

    @Override
    public boolean sometimesNeedsStartingValue() {
        return true;
    }
    @Override
    public String getCreateSequenceString(String sequenceName) {
        return "create sequence " + sequenceName + " start with 1";
    }


    @Override
    public String getCreateSequenceString(String sequenceName, int initialValue, int incrementSize) {
        return "create sequence " + sequenceName + " start with " + initialValue + " increment by " + incrementSize;
    }

}
