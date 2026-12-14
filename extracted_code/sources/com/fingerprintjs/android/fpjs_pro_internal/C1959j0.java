package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1959j0 {

    /* renamed from: c, reason: collision with root package name */
    public static int f28227c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28228d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static int f28229e;

    /* renamed from: f, reason: collision with root package name */
    public static int f28230f;

    /* renamed from: a, reason: collision with root package name */
    public final String f28231a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28232b;

    public C1959j0(String str, long j10) {
        this.f28231a = str;
        this.f28232b = j10;
    }

    public static int a() {
        int i10 = f28229e;
        int i11 = i10 % 6644965;
        f28229e = i10 + 1;
        if (i11 != 0) {
            return f28230f;
        }
        int a2 = Rh.C.a(295219395);
        f28230f = a2;
        return a2;
    }
}
