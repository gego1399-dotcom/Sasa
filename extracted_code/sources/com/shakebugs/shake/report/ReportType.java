package com.shakebugs.shake.report;

/* loaded from: classes4.dex */
public enum ReportType {
    MANUAL("manual"),
    AUTOMATIC("automatic"),
    FATAL("fatal"),
    NON_FATAL("non_fatal");

    private final String value;

    ReportType(String str) {
        this.value = str;
    }

    public static boolean isCrashReport(String str) {
        if (str == null) {
            return false;
        }
        return str.equals(FATAL.value) || str.equals(NON_FATAL.value);
    }

    public static boolean isFeedbackReport(String str) {
        if (str == null) {
            return false;
        }
        return str.equals(MANUAL.value) || str.equals(AUTOMATIC.value);
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
