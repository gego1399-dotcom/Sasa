package com.braze.requests.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f25096a;

    public a(Context context) {
        Intrinsics.d(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("persistent.com.braze.requests.metadata.last_req_at", 0);
        Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
        this.f25096a = sharedPreferences;
    }

    public final long a(d target) {
        Intrinsics.d(target, "target");
        String f6 = j0.f.f(target.a().hashCode(), "uri-");
        long j10 = this.f25096a.getLong(f6, 0L);
        long nowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.f25096a.edit().putLong(f6, nowInMilliseconds).apply();
        return Math.min(nowInMilliseconds - j10, 7200000L);
    }

    public final long b(d target) {
        Intrinsics.d(target, "target");
        String a2 = a(target.f25104a);
        long j10 = this.f25096a.getLong(a2, 1L);
        this.f25096a.edit().putLong(a2, 1 + j10).apply();
        return j10;
    }

    public final void c(d target) {
        Intrinsics.d(target, "target");
        this.f25096a.edit().putLong(a(target.f25104a), 1L).apply();
    }

    public static String a(String str) {
        return j0.f.f(str.hashCode(), "uri-at-");
    }
}
