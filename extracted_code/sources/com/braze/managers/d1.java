package com.braze.managers;

import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f24637a;

    /* renamed from: b, reason: collision with root package name */
    public Long f24638b;

    /* renamed from: c, reason: collision with root package name */
    public String f24639c;

    /* renamed from: d, reason: collision with root package name */
    public long f24640d;

    /* renamed from: e, reason: collision with root package name */
    public long f24641e;

    /* renamed from: f, reason: collision with root package name */
    public long f24642f;

    public /* synthetic */ d1() {
        this(false, null, null, 0L, 0L, 0L);
    }

    public final String a() {
        return this.f24639c;
    }

    public final Long b() {
        return this.f24638b;
    }

    public final long c() {
        return this.f24640d;
    }

    public final long d() {
        return this.f24641e;
    }

    public final long e() {
        return this.f24642f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f24637a == d1Var.f24637a && Intrinsics.areEqual(this.f24638b, d1Var.f24638b) && Intrinsics.areEqual(this.f24639c, d1Var.f24639c) && this.f24640d == d1Var.f24640d && this.f24641e == d1Var.f24641e && this.f24642f == d1Var.f24642f;
    }

    public final boolean f() {
        return this.f24637a;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f24637a) * 31;
        Long l10 = this.f24638b;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.f24639c;
        return Long.hashCode(this.f24642f) + B.f(B.f((hashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f24640d), 31, this.f24641e);
    }

    public final String toString() {
        boolean z5 = this.f24637a;
        Long l10 = this.f24638b;
        String str = this.f24639c;
        long j10 = this.f24640d;
        long j11 = this.f24641e;
        long j12 = this.f24642f;
        StringBuilder sb2 = new StringBuilder("Config(isEnabled=");
        sb2.append(z5);
        sb2.append(", sdkDebuggerExpirationTime=");
        sb2.append(l10);
        sb2.append(", sdkDebuggerAuthCode=");
        sb2.append(str);
        sb2.append(", sdkDebuggerFlushIntervalBytes=");
        sb2.append(j10);
        B.y(sb2, ", sdkDebuggerFlushIntervalSeconds=", j11, ", sdkDebuggerMaxPayloadBytes=");
        return C.l(j12, ")", sb2);
    }

    public d1(boolean z5, Long l10, String str, long j10, long j11, long j12) {
        this.f24637a = z5;
        this.f24638b = l10;
        this.f24639c = str;
        this.f24640d = j10;
        this.f24641e = j11;
        this.f24642f = j12;
    }
}
