package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.google.android.recaptcha.internal.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2382b {

    /* renamed from: a, reason: collision with root package name */
    public static final E6 f32181a;

    /* renamed from: b, reason: collision with root package name */
    public static final D6 f32182b;

    /* renamed from: c, reason: collision with root package name */
    public static final C2488m6 f32183c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2470k6 f32184d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2488m6 f32185e;

    /* renamed from: f, reason: collision with root package name */
    public static final C2470k6 f32186f;

    /* renamed from: g, reason: collision with root package name */
    public static final Ve.a f32187g;

    static {
        C2534s a2 = U6.a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        C2534s a10 = U6.a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
        f32181a = new E6(W7.class);
        f32182b = new D6(a2);
        f32183c = new C2488m6(Z7.class, C2604z6.f32866k);
        f32184d = new C2470k6(a10, C2604z6.f32867l);
        f32185e = new C2488m6(X7.class, P.f31905k);
        f32186f = new C2470k6(a2, P.f31906l);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        EnumC2426f7 enumC2426f7 = EnumC2426f7.SHA256;
        V7 v72 = V7.f32108b;
        hashMap.put(enumC2426f7, v72);
        hashMap2.put(v72, enumC2426f7);
        EnumC2426f7 enumC2426f72 = EnumC2426f7.SHA384;
        V7 v73 = V7.f32109c;
        hashMap.put(enumC2426f72, v73);
        hashMap2.put(v73, enumC2426f72);
        EnumC2426f7 enumC2426f73 = EnumC2426f7.SHA512;
        V7 v74 = V7.f32110d;
        hashMap.put(enumC2426f73, v74);
        hashMap2.put(v74, enumC2426f73);
        f32187g = new Ve.a(29, Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2), false);
    }

    public static U5 a(U5 u52) {
        if (u52.equals(U5.f32057G)) {
            return U5.n;
        }
        if (u52.equals(U5.f32054D)) {
            return U5.f32071l;
        }
        if (u52.equals(U5.f32055E)) {
            return U5.f32072o;
        }
        if (u52.equals(U5.f32056F)) {
            return U5.m;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(u52)));
    }

    public static U5 b(U5 u52) {
        if (u52 == U5.n) {
            return U5.f32057G;
        }
        if (u52 == U5.f32071l) {
            return U5.f32054D;
        }
        if (u52 == U5.f32072o) {
            return U5.f32055E;
        }
        if (u52 == U5.m) {
            return U5.f32056F;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(u52.f32084b));
    }

    public static C2596y7 c(Z7 z72) {
        C2587x7 B10 = C2596y7.B();
        W7 w72 = z72.f32150d;
        C2551t7 x10 = C2560u7.x();
        EnumC2426f7 enumC2426f7 = (EnumC2426f7) f32187g.u(w72.f32123d);
        x10.b();
        ((C2560u7) x10.f31925b).z(enumC2426f7);
        C2560u7 c2560u7 = (C2560u7) x10.e();
        B10.b();
        ((C2596y7) B10.f31925b).E(c2560u7);
        byte[] h6 = M6.h(z72.f32151e);
        C c2 = E.f31594b;
        C J10 = E.J(0, h6.length, h6);
        B10.b();
        ((C2596y7) B10.f31925b).F(J10);
        byte[] h10 = M6.h(z72.f32150d.f32121b);
        C J11 = E.J(0, h10.length, h10);
        B10.b();
        ((C2596y7) B10.f31925b).G(J11);
        return (C2596y7) B10.e();
    }

    public static C2446i0 d(E e10) {
        return new C2446i0(new BigInteger(1, e10.L()));
    }
}
