package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* loaded from: classes3.dex */
public abstract class l8 {

    /* renamed from: a, reason: collision with root package name */
    public static final E6 f32493a;

    /* renamed from: b, reason: collision with root package name */
    public static final D6 f32494b;

    /* renamed from: c, reason: collision with root package name */
    public static final C2488m6 f32495c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2470k6 f32496d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2488m6 f32497e;

    /* renamed from: f, reason: collision with root package name */
    public static final C2470k6 f32498f;

    static {
        C2534s a2 = U6.a("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        C2534s a10 = U6.a("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
        f32493a = new E6(H7.class);
        f32494b = new D6(a2);
        f32495c = new C2488m6(K7.class, C2604z6.f32858c);
        f32496d = new C2470k6(a10, C2604z6.f32859d);
        f32497e = new C2488m6(J7.class, C2604z6.f32860e);
        f32498f = new C2470k6(a2, C2604z6.f32861f);
    }

    public static U5 a(U5 u52) {
        if (u52.equals(U5.f32078v)) {
            return U5.f32071l;
        }
        if (u52.equals(U5.f32079w)) {
            return U5.f32072o;
        }
        if (u52.equals(U5.f32081y)) {
            return U5.n;
        }
        if (u52.equals(U5.f32080x)) {
            return U5.m;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(u52.f32084b));
    }

    public static U5 b(EnumC2426f7 enumC2426f7) {
        int ordinal = enumC2426f7.ordinal();
        if (ordinal == 2) {
            return U5.f32075r;
        }
        if (ordinal == 3) {
            return U5.f32074q;
        }
        if (ordinal == 4) {
            return U5.f32076s;
        }
        int a2 = enumC2426f7.a();
        throw new GeneralSecurityException(A.B.j(a2, "Unable to parse HashType: ", new StringBuilder(String.valueOf(a2).length() + 26)));
    }

    public static U5 c(U5 u52) {
        if (u52.equals(U5.f32071l)) {
            return U5.f32078v;
        }
        if (u52.equals(U5.f32072o)) {
            return U5.f32079w;
        }
        if (u52.equals(U5.m)) {
            return U5.f32080x;
        }
        if (u52.equals(U5.n)) {
            return U5.f32081y;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(u52.f32084b));
    }

    public static int d(F7 f72) {
        if (f72.equals(F7.f31662c)) {
            return 33;
        }
        if (f72.equals(F7.f31663d)) {
            return 49;
        }
        if (f72.equals(F7.f31664e)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(f72.f31665a));
    }

    public static C2381a7 e(K7 k72) {
        EnumC2426f7 enumC2426f7;
        int i10;
        int d7 = d(k72.f31816d.f31770b);
        ECPoint eCPoint = k72.f31817e;
        Z6 B10 = C2381a7.B();
        H7 h72 = k72.f31816d;
        V6 x10 = W6.x();
        U5 u52 = h72.f31771c;
        if (u52.equals(U5.f32074q)) {
            enumC2426f7 = EnumC2426f7.SHA256;
        } else if (u52.equals(U5.f32075r)) {
            enumC2426f7 = EnumC2426f7.SHA384;
        } else {
            if (!u52.equals(U5.f32076s)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(u52.f32084b));
            }
            enumC2426f7 = EnumC2426f7.SHA512;
        }
        x10.b();
        ((W6) x10.f31925b).z(enumC2426f7);
        F7 f72 = h72.f31770b;
        int i11 = 4;
        if (f72.equals(F7.f31662c)) {
            i10 = 4;
        } else if (f72.equals(F7.f31663d)) {
            i10 = 5;
        } else {
            if (!f72.equals(F7.f31664e)) {
                throw new GeneralSecurityException("Unable to serialize CurveType ".concat(f72.f31665a));
            }
            i10 = 6;
        }
        x10.b();
        ((W6) x10.f31925b).C(i10);
        U5 u53 = h72.f31769a;
        if (u53.equals(U5.f32077t)) {
            i11 = 3;
        } else if (!u53.equals(U5.u)) {
            throw new GeneralSecurityException("Unable to serialize SignatureEncoding ".concat(u53.f32084b));
        }
        x10.b();
        ((W6) x10.f31925b).D(i11);
        W6 w6 = (W6) x10.e();
        B10.b();
        ((C2381a7) B10.f31925b).E(w6);
        byte[] q5 = M6.q(eCPoint.getAffineX(), d7);
        C c2 = E.f31594b;
        C J10 = E.J(0, q5.length, q5);
        B10.b();
        ((C2381a7) B10.f31925b).F(J10);
        byte[] q10 = M6.q(eCPoint.getAffineY(), d7);
        C J11 = E.J(0, q10.length, q10);
        B10.b();
        ((C2381a7) B10.f31925b).G(J11);
        return (C2381a7) B10.e();
    }

    public static F7 f(int i10) {
        int i11 = i10 - 2;
        if (i11 == 2) {
            return F7.f31662c;
        }
        if (i11 == 3) {
            return F7.f31663d;
        }
        if (i11 == 4) {
            return F7.f31664e;
        }
        if (i10 != 1) {
            throw new GeneralSecurityException(A.B.j(i11, "Unable to parse EllipticCurveType: ", new StringBuilder(String.valueOf(i11).length() + 35)));
        }
        AbstractC2374a0.a();
        throw null;
    }

    public static U5 g(int i10) {
        int i11 = i10 - 2;
        if (i11 == 1) {
            return U5.f32077t;
        }
        if (i11 == 2) {
            return U5.u;
        }
        if (i10 != 1) {
            throw new GeneralSecurityException(A.B.j(i11, "Unable to parse EcdsaSignatureEncoding: ", new StringBuilder(String.valueOf(i11).length() + 40)));
        }
        AbstractC2374a0.a();
        throw null;
    }
}
