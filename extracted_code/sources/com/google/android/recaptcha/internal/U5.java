package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class U5 {

    /* renamed from: A, reason: collision with root package name */
    public static final U5 f32051A;

    /* renamed from: B, reason: collision with root package name */
    public static final U5 f32052B;

    /* renamed from: C, reason: collision with root package name */
    public static final U5 f32053C;

    /* renamed from: D, reason: collision with root package name */
    public static final U5 f32054D;

    /* renamed from: E, reason: collision with root package name */
    public static final U5 f32055E;

    /* renamed from: F, reason: collision with root package name */
    public static final U5 f32056F;

    /* renamed from: G, reason: collision with root package name */
    public static final U5 f32057G;

    /* renamed from: H, reason: collision with root package name */
    public static final U5 f32058H;

    /* renamed from: I, reason: collision with root package name */
    public static final U5 f32059I;

    /* renamed from: J, reason: collision with root package name */
    public static final U5 f32060J;

    /* renamed from: K, reason: collision with root package name */
    public static final U5 f32061K;

    /* renamed from: c, reason: collision with root package name */
    public static final U5 f32062c;

    /* renamed from: d, reason: collision with root package name */
    public static final U5 f32063d;

    /* renamed from: e, reason: collision with root package name */
    public static final U5 f32064e;

    /* renamed from: f, reason: collision with root package name */
    public static final U5 f32065f;

    /* renamed from: g, reason: collision with root package name */
    public static final U5 f32066g;

    /* renamed from: h, reason: collision with root package name */
    public static final U5 f32067h;

    /* renamed from: i, reason: collision with root package name */
    public static final U5 f32068i;

    /* renamed from: j, reason: collision with root package name */
    public static final U5 f32069j;

    /* renamed from: k, reason: collision with root package name */
    public static final U5 f32070k;

    /* renamed from: l, reason: collision with root package name */
    public static final U5 f32071l;
    public static final U5 m;
    public static final U5 n;

    /* renamed from: o, reason: collision with root package name */
    public static final U5 f32072o;

    /* renamed from: p, reason: collision with root package name */
    public static final U5 f32073p;

    /* renamed from: q, reason: collision with root package name */
    public static final U5 f32074q;

    /* renamed from: r, reason: collision with root package name */
    public static final U5 f32075r;

    /* renamed from: s, reason: collision with root package name */
    public static final U5 f32076s;

    /* renamed from: t, reason: collision with root package name */
    public static final U5 f32077t;
    public static final U5 u;

    /* renamed from: v, reason: collision with root package name */
    public static final U5 f32078v;

    /* renamed from: w, reason: collision with root package name */
    public static final U5 f32079w;

    /* renamed from: x, reason: collision with root package name */
    public static final U5 f32080x;

    /* renamed from: y, reason: collision with root package name */
    public static final U5 f32081y;

    /* renamed from: z, reason: collision with root package name */
    public static final U5 f32082z;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32083a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32084b;

    static {
        int i10 = 0;
        f32062c = new U5("ENABLED", i10);
        f32063d = new U5("DISABLED", i10);
        f32064e = new U5("DESTROYED", i10);
        int i11 = 1;
        f32065f = new U5("UNKNOWN_KEYMATERIAL", i11);
        f32066g = new U5("SYMMETRIC", i11);
        f32067h = new U5("ASYMMETRIC_PRIVATE", i11);
        f32068i = new U5("ASYMMETRIC_PUBLIC", i11);
        f32069j = new U5("REMOTE", i11);
        int i12 = 2;
        f32070k = new U5("UNKNOWN_PREFIX", i12);
        f32071l = new U5("TINK", i12);
        m = new U5("LEGACY", i12);
        n = new U5("RAW", i12);
        f32072o = new U5("CRUNCHY", i12);
        f32073p = new U5("WITH_ID_REQUIREMENT", i12);
        int i13 = 3;
        f32074q = new U5("SHA256", i13);
        f32075r = new U5("SHA384", i13);
        f32076s = new U5("SHA512", i13);
        int i14 = 4;
        f32077t = new U5("IEEE_P1363", i14);
        u = new U5("DER", i14);
        int i15 = 5;
        f32078v = new U5("TINK", i15);
        f32079w = new U5("CRUNCHY", i15);
        f32080x = new U5("LEGACY", i15);
        f32081y = new U5("NO_PREFIX", i15);
        int i16 = 6;
        f32082z = new U5("TINK", i16);
        f32051A = new U5("CRUNCHY", i16);
        f32052B = new U5("LEGACY", i16);
        f32053C = new U5("NO_PREFIX", i16);
        int i17 = 7;
        f32054D = new U5("TINK", i17);
        f32055E = new U5("CRUNCHY", i17);
        f32056F = new U5("LEGACY", i17);
        f32057G = new U5("NO_PREFIX", i17);
        int i18 = 8;
        f32058H = new U5("TINK", i18);
        f32059I = new U5("CRUNCHY", i18);
        f32060J = new U5("LEGACY", i18);
        f32061K = new U5("NO_PREFIX", i18);
    }

    public /* synthetic */ U5(String str, int i10) {
        this.f32083a = i10;
        this.f32084b = str;
    }

    public final String toString() {
        switch (this.f32083a) {
        }
        return this.f32084b;
    }
}
