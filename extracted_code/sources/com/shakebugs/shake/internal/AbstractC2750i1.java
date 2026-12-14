package com.shakebugs.shake.internal;

import com.shakebugs.shake.report.ShakeReportData;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.shakebugs.shake.internal.i1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2750i1 {

    /* renamed from: a, reason: collision with root package name */
    private static ShakeReportData f40650a;

    /* renamed from: b, reason: collision with root package name */
    private static final Map f40651b = new HashMap();

    public static void a(ShakeReportData shakeReportData) {
        f40650a = shakeReportData;
    }

    public static Map b() {
        return f40651b;
    }

    public static ShakeReportData c() {
        return f40650a;
    }

    public static void a(String str, String str2) {
        f40651b.put(str, str2);
    }

    public static void a() {
        f40651b.clear();
    }
}
