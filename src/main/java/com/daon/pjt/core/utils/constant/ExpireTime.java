package com.daon.pjt.core.utils.constant;

/**
 * new Date().getTime() Const 설정
 */
public class ExpireTime {

    public static final long SECONDS = 1000L;
    public static final long MIN_HALF = (1000L * 30);
    public static final long MIN = (1000L * 60);
    public static final long HOURS_HALF = (1000L * 60 * 30);
    public static final long HOURS = (1000L * 60 * 60);
    public static final long DAY_HALF = (1000L * 60 * 60 * 12);
    public static final long DAY = (1000L * 60 * 60 * 24);
    public static final long MONTH_HALF = (1000L * 60 * 60 * 24 * 15);
    public static final long MONTH = (1000L * 60 * 60 * 24 * 30);
    public static final long YEAR_HALF = (1000L * 60 * 60 * 24 * 30 * 6);
    public static final long YEAR = (1000L * 60 * 60 * 24 * 30 * 12);
}
