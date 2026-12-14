package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.google.android.recaptcha.internal.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2400d {

    /* renamed from: a, reason: collision with root package name */
    public static final E6 f32234a;

    /* renamed from: b, reason: collision with root package name */
    public static final D6 f32235b;

    /* renamed from: c, reason: collision with root package name */
    public static final C2488m6 f32236c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2470k6 f32237d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2488m6 f32238e;

    /* renamed from: f, reason: collision with root package name */
    public static final C2470k6 f32239f;

    /* renamed from: g, reason: collision with root package name */
    public static final Ve.a f32240g;

    static {
        C2534s a2 = U6.a("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        C2534s a10 = U6.a("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
        f32234a = new E6(d8.class);
        f32235b = new D6(a2);
        f32236c = new C2488m6(f8.class, P.m);
        f32237d = new C2470k6(a10, P.n);
        f32238e = new C2488m6(e8.class, P.f31907o);
        f32239f = new C2470k6(a2, P.f31908p);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        EnumC2426f7 enumC2426f7 = EnumC2426f7.SHA256;
        c8 c8Var = c8.f32230b;
        hashMap.put(enumC2426f7, c8Var);
        hashMap2.put(c8Var, enumC2426f7);
        EnumC2426f7 enumC2426f72 = EnumC2426f7.SHA384;
        c8 c8Var2 = c8.f32231c;
        hashMap.put(enumC2426f72, c8Var2);
        hashMap2.put(c8Var2, enumC2426f72);
        EnumC2426f7 enumC2426f73 = EnumC2426f7.SHA512;
        c8 c8Var3 = c8.f32232d;
        hashMap.put(enumC2426f73, c8Var3);
        hashMap2.put(c8Var3, enumC2426f73);
        f32240g = new Ve.a(29, Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2), false);
    }

    public static U5 a(U5 u52) {
        if (u52.equals(U5.f32061K)) {
            return U5.n;
        }
        if (u52.equals(U5.f32058H)) {
            return U5.f32071l;
        }
        if (u52.equals(U5.f32059I)) {
            return U5.f32072o;
        }
        if (u52.equals(U5.f32060J)) {
            return U5.m;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(u52)));
    }

    public static U5 b(U5 u52) {
        if (u52 == U5.n) {
            return U5.f32061K;
        }
        if (u52 == U5.f32071l) {
            return U5.f32058H;
        }
        if (u52 == U5.f32072o) {
            return U5.f32059I;
        }
        if (u52 == U5.m) {
            return U5.f32060J;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(u52.f32084b));
    }

    public static E7 c(f8 f8Var) {
        D7 B10 = E7.B();
        d8 d8Var = f8Var.f32330d;
        C2605z7 z5 = A7.z();
        c8 c8Var = d8Var.f32259d;
        Ve.a aVar = f32240g;
        EnumC2426f7 enumC2426f7 = (EnumC2426f7) aVar.u(c8Var);
        z5.b();
        ((A7) z5.f31925b).B(enumC2426f7);
        EnumC2426f7 enumC2426f72 = (EnumC2426f7) aVar.u(d8Var.f32260e);
        z5.b();
        ((A7) z5.f31925b).C(enumC2426f72);
        int i10 = d8Var.f32261f;
        z5.b();
        ((A7) z5.f31925b).D(i10);
        A7 a72 = (A7) z5.e();
        B10.b();
        ((E7) B10.f31925b).F(a72);
        byte[] h6 = M6.h(f8Var.f32331e);
        C c2 = E.f31594b;
        C J10 = E.J(0, h6.length, h6);
        B10.b();
        ((E7) B10.f31925b).G(J10);
        byte[] h10 = M6.h(f8Var.f32330d.f32257b);
        C J11 = E.J(0, h10.length, h10);
        B10.b();
        ((E7) B10.f31925b).H(J11);
        B10.b();
        ((E7) B10.f31925b).E(0);
        return (E7) B10.e();
    }

    public static C2446i0 d(E e10) {
        return new C2446i0(new BigInteger(1, e10.L()));
    }
}
