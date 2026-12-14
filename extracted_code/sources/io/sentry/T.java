package io.sentry;

import java.util.Locale;

/* loaded from: classes4.dex */
public enum T implements U {
    NANOSECOND,
    MICROSECOND,
    MILLISECOND,
    SECOND,
    MINUTE,
    HOUR,
    DAY,
    WEEK;

    @Override // io.sentry.U
    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }
}
