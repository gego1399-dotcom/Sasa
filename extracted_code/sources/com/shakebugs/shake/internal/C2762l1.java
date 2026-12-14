package com.shakebugs.shake.internal;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.l1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2762l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2762l1 f40787a = new C2762l1();

    private C2762l1() {
    }

    public static final String a() {
        return a(Calendar.getInstance().getTimeInMillis(), null, 2, null);
    }

    public static final String b(String dateString) {
        Intrinsics.d(dateString, "dateString");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSSZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date parse = simpleDateFormat.parse(dateString);
            if (parse == null) {
                return "";
            }
            String format = new SimpleDateFormat("d EEE, HH:mm", Locale.getDefault()).format(parse);
            Intrinsics.c(format, "outputFormat.format(date)");
            return format;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final long c(String dateString) {
        Intrinsics.d(dateString, "dateString");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSSZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date parse = simpleDateFormat.parse(dateString);
            if (parse == null) {
                parse = new Date();
            }
            return parse.getTime();
        } catch (ParseException unused) {
            return 0L;
        }
    }

    public static /* synthetic */ String a(long j10, TimeZone timeZone, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            timeZone = TimeZone.getTimeZone("UTC");
            Intrinsics.c(timeZone, "getTimeZone(\"UTC\")");
        }
        return a(j10, timeZone);
    }

    public static final String a(long j10, TimeZone timeZone) {
        Intrinsics.d(timeZone, "timeZone");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSSZ", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        String format = simpleDateFormat.format(calendar.getTime());
        Intrinsics.c(format, "format.format(date)");
        return format;
    }

    public final String a(String str) {
        if (str == null) {
            return "";
        }
        try {
            StringBuilder sb2 = new StringBuilder(str.length() - 3);
            sb2.append((CharSequence) str, 0, 22);
            sb2.append((CharSequence) str, 25, str.length());
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
