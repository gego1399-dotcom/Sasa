package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2141c6 {

    /* renamed from: c, reason: collision with root package name */
    public static final C2141c6 f30168c = new C2141c6(Z5.b(), W5.z());

    /* renamed from: a, reason: collision with root package name */
    public final Z5 f30169a;

    /* renamed from: b, reason: collision with root package name */
    public final W5 f30170b;

    public C2141c6(Z5 z5, W5 w52) {
        z5.getClass();
        this.f30169a = z5;
        this.f30170b = w52;
    }

    public static C2141c6 a(Y y6, boolean z5) {
        Z5 b7;
        int E10 = y6.E();
        if (E10 > 1) {
            throw new C2364z0(Rh.C.t(new StringBuilder(String.valueOf(E10).length() + 44), "Unsupported version: ", E10, ". Current version is: 1"));
        }
        y6.E();
        int c2 = y6.c(y6.C());
        C2155e0 c2155e0 = C2155e0.f30189a;
        int i10 = O.f29847a;
        W5 y10 = W5.y(y6, C2155e0.f30190b);
        y6.d(c2);
        X5 a2 = X5.a();
        try {
            if (z5) {
                int c4 = y6.c(y6.C());
                b7 = a2.c(y6);
                if (y6.e() != 0) {
                    throw new C2364z0("Unexpected bytes remaining after FlagsBlob parsing.");
                }
                y6.d(c4);
            } else {
                b7 = a2.b(y6.B());
            }
            a2.close();
            return new C2141c6(b7, y10);
        } catch (Throwable th2) {
            try {
                a2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
