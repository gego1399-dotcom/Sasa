package com.braze.requests.util;

import A.B;
import a6.C1131a;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f25108a;

    /* renamed from: b, reason: collision with root package name */
    public int f25109b;

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f25110c;

    /* renamed from: d, reason: collision with root package name */
    public long f25111d;

    /* renamed from: e, reason: collision with root package name */
    public double f25112e;

    public f(int i10, int i11, SharedPreferences storage) {
        Intrinsics.d(storage, "storage");
        this.f25108a = i10;
        this.f25109b = i11;
        this.f25110c = storage;
        this.f25111d = storage.getLong("last_call_at_ms", 0L);
        this.f25112e = storage.getFloat("current_token_count", this.f25108a < 1 ? 1 : r3);
    }

    public final double a(long j10) {
        double d7 = this.f25112e;
        double d8 = j10 - this.f25111d;
        int i10 = this.f25109b;
        if (i10 < 1) {
            i10 = 1;
        }
        return Math.min(((d8 / i10) / 1000) + d7, this.f25108a >= 1 ? r0 : 1);
    }

    public final long b() {
        double a2 = a(DateTimeUtils.nowInMillisecondsSystemClock());
        this.f25112e = a2;
        this.f25110c.edit().putFloat("current_token_count", (float) a2).apply();
        double d7 = this.f25112e;
        if (d7 >= 1.0d) {
            return 0L;
        }
        return Math.max(0L, (long) ((1 - d7) * (this.f25109b >= 1 ? r0 : 1) * 1000));
    }

    public final String toString() {
        int i10 = this.f25108a;
        if (i10 < 1) {
            i10 = 1;
        }
        double d7 = i10;
        int i11 = this.f25109b;
        int i12 = i11 >= 1 ? i11 : 1;
        String formatDateFromMillis$default = DateTimeUtils.formatDateFromMillis$default(this.f25111d, null, null, 3, null);
        long j10 = this.f25111d;
        double a2 = a(DateTimeUtils.nowInMillisecondsSystemClock());
        StringBuilder sb2 = new StringBuilder("(capacity=");
        sb2.append(d7);
        sb2.append(", refillRate=");
        sb2.append(i12);
        sb2.append(", lastCallAt='");
        sb2.append(formatDateFromMillis$default);
        B.y(sb2, "', lastCallAt raw value='", j10, "', currentTokenCount=");
        sb2.append(a2);
        sb2.append(")");
        return sb2.toString();
    }

    public final void a() {
        long nowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        double a2 = a(nowInMillisecondsSystemClock);
        this.f25112e = a2;
        this.f25110c.edit().putFloat("current_token_count", (float) a2).apply();
        this.f25111d = nowInMillisecondsSystemClock;
        this.f25110c.edit().putLong("last_call_at_ms", nowInMillisecondsSystemClock).apply();
        double d7 = this.f25112e;
        if (d7 < 1.0d) {
            return;
        }
        double d8 = d7 - 1;
        this.f25112e = d8;
        this.f25110c.edit().putFloat("current_token_count", (float) d8).apply();
    }

    public static final String b(int i10, int i11) {
        return j0.f.g(i10, "TokenBucketRateLimiter updated with new capacity: ", i11, " and refill rate: ");
    }

    public final void a(int i10, int i11) {
        if (i10 < 1 || i11 < 1) {
            return;
        }
        if (this.f25108a == i10 && this.f25109b == i11) {
            return;
        }
        this.f25108a = i10;
        this.f25109b = i11;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C1131a(i10, i11, 0), 6, (Object) null);
    }
}
