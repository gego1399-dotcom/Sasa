package com.deliveryhero.perseus.common;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"createTimeStamp", "", "date", "Ljava/util/Calendar;", "Ljava/util/Date;", "timeZone", "Ljava/util/TimeZone;", "perseus.common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TimeHelperKt {
    public static final String createTimeStamp(Calendar date) {
        Intrinsics.d(date, "date");
        Date time = date.getTime();
        Intrinsics.c(time, "getTime(...)");
        TimeZone timeZone = date.getTimeZone();
        Intrinsics.c(timeZone, "getTimeZone(...)");
        return createTimeStamp(time, timeZone);
    }

    public static /* synthetic */ String createTimeStamp$default(Date date, TimeZone timeZone, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            timeZone = TimeZone.getTimeZone("UTC");
            Intrinsics.c(timeZone, "getTimeZone(...)");
        }
        return createTimeStamp(date, timeZone);
    }

    public static final String createTimeStamp(Date date, TimeZone timeZone) {
        Intrinsics.d(date, "date");
        Intrinsics.d(timeZone, "timeZone");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'.'SSSSSSZ", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(timeZone);
        String sb2 = new StringBuilder(simpleDateFormat.format(date)).insert(r3.length() - 2, ":").toString();
        Intrinsics.c(sb2, "toString(...)");
        return sb2;
    }
}
