package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;

/* loaded from: classes3.dex */
public abstract class n8 {

    /* renamed from: a, reason: collision with root package name */
    public static final E6 f32550a;

    /* renamed from: b, reason: collision with root package name */
    public static final D6 f32551b;

    /* renamed from: c, reason: collision with root package name */
    public static final C2488m6 f32552c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2470k6 f32553d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2488m6 f32554e;

    /* renamed from: f, reason: collision with root package name */
    public static final C2470k6 f32555f;

    static {
        C2534s a2 = U6.a("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        C2534s a10 = U6.a("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
        f32550a = new E6(M7.class);
        f32551b = new D6(a2);
        f32552c = new C2488m6(Q7.class, C2604z6.f32862g);
        f32553d = new C2470k6(a10, C2604z6.f32863h);
        f32554e = new C2488m6(N7.class, C2604z6.f32864i);
        f32555f = new C2470k6(a2, C2604z6.f32865j);
    }

    public static U5 a(U5 u52) {
        if (u52.equals(U5.f32053C)) {
            return U5.n;
        }
        if (u52.equals(U5.f32082z)) {
            return U5.f32071l;
        }
        if (u52.equals(U5.f32051A)) {
            return U5.f32072o;
        }
        if (u52.equals(U5.f32052B)) {
            return U5.m;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(u52.f32084b));
    }

    public static U5 b(U5 u52) {
        if (u52 == U5.n) {
            return U5.f32053C;
        }
        if (u52 == U5.f32071l) {
            return U5.f32082z;
        }
        if (u52 == U5.f32072o) {
            return U5.f32051A;
        }
        if (u52 == U5.m) {
            return U5.f32052B;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(u52.f32084b));
    }

    public static C2417e7 c(Q7 q72) {
        C2408d7 z5 = C2417e7.z();
        byte[] b7 = q72.f31937e.b();
        C J10 = E.J(0, b7.length, b7);
        z5.b();
        ((C2417e7) z5.f31925b).C(J10);
        return (C2417e7) z5.e();
    }
}
