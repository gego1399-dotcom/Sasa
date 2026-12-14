package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class D8 implements C8, O8, d9 {

    /* renamed from: i, reason: collision with root package name */
    public static final String f29629i = new String();

    /* renamed from: a, reason: collision with root package name */
    public final Level f29630a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29631b;

    /* renamed from: c, reason: collision with root package name */
    public H8 f29632c;

    /* renamed from: d, reason: collision with root package name */
    public K8 f29633d;

    /* renamed from: e, reason: collision with root package name */
    public T8 f29634e;

    /* renamed from: f, reason: collision with root package name */
    public C2174g f29635f;

    /* renamed from: g, reason: collision with root package name */
    public Object[] f29636g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ E0 f29637h;

    public D8(E0 e02, Level level) {
        Objects.requireNonNull(e02);
        this.f29637h = e02;
        AbstractC2144d.f30180a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.f29632c = null;
        this.f29633d = null;
        this.f29634e = null;
        this.f29635f = null;
        this.f29636g = null;
        AbstractC2280q5.a(level, "level");
        this.f29630a = level;
        this.f29631b = nanos;
    }

    @Override // com.google.android.gms.internal.measurement.O8
    public final O8 F() {
        J8 j82 = new J8();
        j82.f29766b = 0;
        if (this.f29633d == null) {
            this.f29633d = j82;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.O8
    public final O8 a(Throwable th2) {
        P8 p82 = G8.f29700a;
        AbstractC2280q5.a(p82, "metadata key");
        if (th2 != null) {
            d(p82, th2);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0131  */
    @Override // com.google.android.gms.internal.measurement.O8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r13, java.lang.Object[] r14) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D8.b(java.lang.String, java.lang.Object[]):void");
    }

    public final AbstractC2184h c() {
        H8 h82 = this.f29632c;
        return h82 != null ? h82 : f9.f30206d;
    }

    public final void d(P8 p82, Object obj) {
        if (this.f29632c == null) {
            H8 h82 = new H8();
            h82.f29728d = new Object[8];
            h82.f29729e = 0;
            this.f29632c = h82;
        }
        this.f29632c.f(p82, obj);
    }
}
