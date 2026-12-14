package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.d3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1932d3 {

    /* renamed from: o, reason: collision with root package name */
    public static int f28023o;

    /* renamed from: p, reason: collision with root package name */
    public static int f28024p;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f28025a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28026b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28027c;

    /* renamed from: d, reason: collision with root package name */
    public final int f28028d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f28029e;

    /* renamed from: f, reason: collision with root package name */
    public final long f28030f;

    /* renamed from: g, reason: collision with root package name */
    public final int f28031g;

    /* renamed from: h, reason: collision with root package name */
    public final int f28032h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f28033i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f28034j;

    /* renamed from: k, reason: collision with root package name */
    public final long f28035k;

    /* renamed from: l, reason: collision with root package name */
    public final int f28036l;
    public final boolean m;
    public final boolean n;

    public C1932d3(boolean z5, long j10, int i10, int i11, boolean z6, long j11, int i12, int i13, boolean z10, boolean z11, long j12, int i14, boolean z12, boolean z13) {
        this.f28025a = z5;
        this.f28026b = j10;
        this.f28027c = i10;
        this.f28028d = i11;
        this.f28029e = z6;
        this.f28030f = j11;
        this.f28031g = i12;
        this.f28032h = i13;
        this.f28033i = z10;
        this.f28034j = z11;
        this.f28035k = j12;
        this.f28036l = i14;
        this.m = z12;
        this.n = z13;
    }

    public static int a() {
        int i10 = f28023o;
        int i11 = i10 % 6354475;
        f28023o = i10 + 1;
        if (i11 != 0) {
            return f28024p;
        }
        int i12 = (int) Runtime.getRuntime().totalMemory();
        f28024p = i12;
        return i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1932d3)) {
            return false;
        }
        C1932d3 c1932d3 = (C1932d3) obj;
        return this.f28025a == c1932d3.f28025a && this.f28026b == c1932d3.f28026b && this.f28027c == c1932d3.f28027c && this.f28028d == c1932d3.f28028d && this.f28029e == c1932d3.f28029e && this.f28030f == c1932d3.f28030f && this.f28031g == c1932d3.f28031g && this.f28032h == c1932d3.f28032h && this.f28033i == c1932d3.f28033i && this.f28034j == c1932d3.f28034j && this.f28035k == c1932d3.f28035k && this.f28036l == c1932d3.f28036l && this.m == c1932d3.m && this.n == c1932d3.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + A.B.h(A.B.e(this.f28036l, A.B.f(A.B.h(A.B.h(A.B.e(this.f28032h, A.B.e(this.f28031g, A.B.f(A.B.h(A.B.e(this.f28028d, A.B.e(this.f28027c, A.B.f(Boolean.hashCode(this.f28025a) * 31, 31, this.f28026b), 31), 31), 31, this.f28029e), 31, this.f28030f), 31), 31), 31, this.f28033i), 31, this.f28034j), 31, this.f28035k), 31), 31, this.m);
    }

    public final String toString() {
        return "";
    }
}
