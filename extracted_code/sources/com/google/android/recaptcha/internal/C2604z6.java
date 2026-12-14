package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import vi.C5066c;

/* renamed from: com.google.android.recaptcha.internal.z6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2604z6 implements InterfaceC2497n6, InterfaceC2479l6 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32857b = new C2604z6(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32858c = new C2604z6(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32859d = new C2604z6(2);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32860e = new C2604z6(3);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32861f = new C2604z6(4);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32862g = new C2604z6(5);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32863h = new C2604z6(6);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32864i = new C2604z6(7);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32865j = new C2604z6(8);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32866k = new C2604z6(9);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ C2604z6 f32867l = new C2604z6(10);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32868a;

    public /* synthetic */ C2604z6(int i10) {
        this.f32868a = i10;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2479l6
    public M6 f(L6 l62) {
        int i10 = 28;
        switch (this.f32868a) {
            case 2:
                E6 e62 = l8.f32493a;
                String str = (String) l62.f31829a;
                if (!str.equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ".concat(String.valueOf(str)));
                }
                try {
                    E e10 = (E) l62.f31831c;
                    M m = M.f31841a;
                    int i11 = AbstractC2570w.f32705a;
                    C2381a7 A9 = C2381a7.A(e10, M.f31841a);
                    if (A9.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    D3 d32 = new D3(4);
                    d32.f31587c = l8.b(A9.x().w());
                    d32.f31585a = l8.g(A9.x().B());
                    d32.f31586b = l8.f(A9.x().A());
                    d32.f31588d = l8.c((U5) l62.f31833e);
                    H7 g8 = d32.g();
                    com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(i10);
                    iVar.f28678c = null;
                    iVar.f28679d = null;
                    iVar.f28677b = g8;
                    iVar.f28678c = new ECPoint(new BigInteger(1, A9.y().L()), new BigInteger(1, A9.z().L()));
                    iVar.f28679d = (Integer) l62.f31834f;
                    return iVar.T();
                } catch (C2392c0 | IllegalArgumentException unused) {
                    throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
                }
            case 3:
            case 5:
            case 7:
            default:
                E6 e63 = AbstractC2382b.f32181a;
                String str2 = (String) l62.f31829a;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ".concat(String.valueOf(str2)));
                }
                try {
                    E e11 = (E) l62.f31831c;
                    M m6 = M.f31841a;
                    int i12 = AbstractC2570w.f32705a;
                    C2596y7 A10 = C2596y7.A(e11, M.f31841a);
                    if (A10.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger = new BigInteger(1, A10.y().L());
                    int bitLength = bigInteger.bitLength();
                    BigInteger bigInteger2 = W7.f32119e;
                    U7 u72 = new U7();
                    u72.f32090c = (V7) AbstractC2382b.f32187g.x(A10.x().w());
                    u72.f32089b = new BigInteger(1, A10.z().L());
                    u72.a(bitLength);
                    u72.f32091d = AbstractC2382b.b((U5) l62.f31833e);
                    W7 b7 = u72.b();
                    C5066c c5066c = new C5066c(29);
                    c5066c.f56856b = b7;
                    c5066c.f56857c = bigInteger;
                    c5066c.f56858d = (Integer) l62.f31834f;
                    return c5066c.P();
                } catch (C2392c0 | IllegalArgumentException unused2) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1PublicKey failed");
                }
            case 4:
                E6 e64 = l8.f32493a;
                String str3 = (String) l62.f31829a;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str3)));
                }
                try {
                    E e12 = (E) l62.f31831c;
                    M m8 = M.f31841a;
                    int i13 = AbstractC2570w.f32705a;
                    Y6 z5 = Y6.z(e12, M.f31841a);
                    if (z5.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C2381a7 x10 = z5.x();
                    if (x10.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    D3 d33 = new D3(4);
                    d33.f31587c = l8.b(x10.x().w());
                    d33.f31585a = l8.g(x10.x().B());
                    d33.f31586b = l8.f(x10.x().A());
                    d33.f31588d = l8.c((U5) l62.f31833e);
                    H7 g9 = d33.g();
                    com.google.android.gms.auth.api.signin.internal.i iVar2 = new com.google.android.gms.auth.api.signin.internal.i(i10);
                    iVar2.f28678c = null;
                    iVar2.f28679d = null;
                    iVar2.f28677b = g9;
                    iVar2.f28678c = new ECPoint(new BigInteger(1, x10.y().L()), new BigInteger(1, x10.z().L()));
                    iVar2.f28679d = (Integer) l62.f31834f;
                    K7 T7 = iVar2.T();
                    I7 i72 = new I7();
                    i72.f31783b = null;
                    i72.f31782a = T7;
                    i72.f31783b = new C2446i0(new BigInteger(1, z5.y().L()));
                    return i72.Q();
                } catch (C2392c0 | IllegalArgumentException unused3) {
                    throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
                }
            case 6:
                E6 e65 = n8.f32550a;
                String str4 = (String) l62.f31829a;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ".concat(String.valueOf(str4)));
                }
                try {
                    E e13 = (E) l62.f31831c;
                    M m10 = M.f31841a;
                    int i14 = AbstractC2570w.f32705a;
                    C2417e7 y6 = C2417e7.y(e13, M.f31841a);
                    if (y6.w() == 0) {
                        return Q7.I(n8.b((U5) l62.f31833e), C2534s.a(y6.x().L()), (Integer) l62.f31834f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (C2392c0 unused4) {
                    throw new GeneralSecurityException("Parsing Ed25519PublicKey failed");
                }
            case 8:
                E6 e66 = n8.f32550a;
                String str5 = (String) l62.f31829a;
                if (!str5.equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str5)));
                }
                try {
                    E e14 = (E) l62.f31831c;
                    M m11 = M.f31841a;
                    int i15 = AbstractC2570w.f32705a;
                    C2399c7 z6 = C2399c7.z(e14, M.f31841a);
                    if (z6.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C2417e7 y10 = z6.y();
                    if (y10.w() == 0) {
                        return N7.I(Q7.I(n8.b((U5) l62.f31833e), C2534s.a(y10.x().L()), (Integer) l62.f31834f), new C2446i0(C2534s.a(z6.x().L())));
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (C2392c0 unused5) {
                    throw new GeneralSecurityException("Parsing Ed25519PrivateKey failed");
                }
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2497n6
    public L6 h(M6 m6) {
        switch (this.f32868a) {
            case 0:
                L6 l62 = ((C2532r6) m6).f32618d;
                Object obj = l62.f31832d;
                return l62;
            case 1:
                K7 k72 = (K7) m6;
                return L6.a("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", l8.e(k72).c(), U5.f32068i, l8.a(k72.f31816d.f31772d), k72.f31819g);
            case 2:
            case 4:
            case 6:
            default:
                Z7 z72 = (Z7) m6;
                return L6.a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", AbstractC2382b.c(z72).c(), U5.f32068i, AbstractC2382b.a(z72.f32150d.f32122c), z72.f32153g);
            case 3:
                J7 j72 = (J7) m6;
                E6 e62 = l8.f32493a;
                int d7 = l8.d(j72.f31799d.f31816d.f31770b);
                X6 A9 = Y6.A();
                K7 k73 = j72.f31799d;
                C2381a7 e10 = l8.e(k73);
                A9.b();
                ((Y6) A9.f31925b).C(e10);
                byte[] q5 = M6.q((BigInteger) j72.f31800e.f32377a, d7);
                C c2 = E.f31594b;
                C J10 = E.J(0, q5.length, q5);
                A9.b();
                ((Y6) A9.f31925b).D(J10);
                return L6.a("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((Y6) A9.e()).c(), U5.f32067h, l8.a(k73.f31816d.f31772d), k73.f31819g);
            case 5:
                Q7 q72 = (Q7) m6;
                return L6.a("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", n8.c(q72).c(), U5.f32068i, n8.a(q72.f31936d.f31857a), q72.f31939g);
            case 7:
                N7 n72 = (N7) m6;
                E6 e63 = n8.f32550a;
                C2390b7 A10 = C2399c7.A();
                C2417e7 c4 = n8.c(n72.f31881d);
                A10.b();
                ((C2399c7) A10.f31925b).D(c4);
                byte[] b7 = ((C2534s) n72.f31882e.f32377a).b();
                C J11 = E.J(0, b7.length, b7);
                A10.b();
                ((C2399c7) A10.f31925b).C(J11);
                C c10 = ((C2399c7) A10.e()).c();
                U5 u52 = U5.f32067h;
                Q7 q73 = n72.f31881d;
                return L6.a("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", c10, u52, n8.a(q73.f31936d.f31857a), q73.f31939g);
        }
    }
}
