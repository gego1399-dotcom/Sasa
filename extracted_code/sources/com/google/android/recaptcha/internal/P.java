package com.google.android.recaptcha.internal;

import R1.AbstractC0752d0;
import android.app.Application;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import nl.AbstractC4453d;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class P implements InterfaceC2473l0, InterfaceC2497n6, InterfaceC2479l6, InterfaceC2490n, InterfaceC2414e4 {

    /* renamed from: c, reason: collision with root package name */
    public static final P f31897c;

    /* renamed from: d, reason: collision with root package name */
    public static final P f31898d;

    /* renamed from: e, reason: collision with root package name */
    public static final P f31899e;

    /* renamed from: g, reason: collision with root package name */
    public static final P f31901g;

    /* renamed from: h, reason: collision with root package name */
    public static final P f31902h;

    /* renamed from: j, reason: collision with root package name */
    public static D3 f31904j;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31909a;

    /* renamed from: b, reason: collision with root package name */
    public static final P f31896b = new P(0);

    /* renamed from: f, reason: collision with root package name */
    public static final P f31900f = new P(3);

    /* renamed from: i, reason: collision with root package name */
    public static final P f31903i = new P(5);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ P f31905k = new P(6);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ P f31906l = new P(7);
    public static final /* synthetic */ P m = new P(8);
    public static final /* synthetic */ P n = new P(9);

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ P f31907o = new P(10);

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ P f31908p = new P(11);

    static {
        int i10 = 2;
        f31897c = new P(i10);
        f31898d = new P(i10);
        f31899e = new P(i10);
        int i11 = 4;
        f31901g = new P(i11);
        f31902h = new P(i11);
    }

    public /* synthetic */ P(int i10) {
        this.f31909a = i10;
    }

    public static final Z i(long j10, Object obj) {
        Z z5 = (Z) I0.f(j10, obj);
        if (((AbstractC2561v) z5).f32686a) {
            return z5;
        }
        int size = z5.size();
        Z h6 = z5.h(size == 0 ? 10 : size + size);
        I0.g(j10, obj, h6);
        return h6;
    }

    public static C2537s2 j(final long j10) {
        return C2537s2.f(new H1() { // from class: com.google.android.recaptcha.internal.P5
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                try {
                    ((C2502o2) obj).f32561a.k(C2537s2.b(j10));
                    return Optional.empty();
                } catch (Q0 unused) {
                    return Optional.of(E2.f31608b);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:228:0x04d1, code lost:
    
        r1 = r1.size();
        r4 = new java.lang.StringBuilder((java.lang.String.valueOf(r5).length() + 34) + java.lang.String.valueOf(r1).length());
        r4.append("Invalid index ");
        r4.append(r5);
        r4.append(" for keyset of size ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0506, code lost:
    
        throw new java.lang.IndexOutOfBoundsException(r4.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m(com.google.android.recaptcha.internal.B1 r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.P.m(com.google.android.recaptcha.internal.B1, java.lang.String):kotlin.Unit");
    }

    public static final C2455j0 n(Object obj, Object obj2) {
        C2455j0 c2455j0 = (C2455j0) obj;
        C2455j0 c2455j02 = (C2455j0) obj2;
        if (!c2455j02.isEmpty()) {
            if (!c2455j0.f32414a) {
                c2455j0 = c2455j0.a();
            }
            c2455j0.c();
            if (!c2455j02.isEmpty()) {
                c2455j0.putAll(c2455j02);
            }
        }
        return c2455j0;
    }

    public static void p(long j10, C2446i0 c2446i0, boolean z5) {
        long[] jArr = {1527337001, 959997459, 671305984, 289023511, 8866124, 1524543404, 741858923, 1040759385, 213594814};
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        long j19 = (((((~j11) & j12) | j13) + ((j11 & j14) | j15)) - j16) + j17;
        long j20 = j18 % 213594814;
        long j21 = z5 ? (j10 + j10) ^ (j10 >> 63) : j10;
        int i10 = 1;
        while (true) {
            long j22 = j19 ^ j20;
            long j23 = j21 >>> 7;
            boolean z6 = j23 != 0 || i10 < 0;
            int i11 = (int) (j21 & j22);
            if (z6) {
                i11 = ((i11 | 128) << 24) >> 24;
            }
            ((ByteArrayOutputStream) c2446i0.f32377a).write((byte) i11);
            if (!z6) {
                return;
            }
            i10++;
            j21 = j23;
        }
    }

    public static boolean q(int i10, Ac.h hVar, Object obj) {
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) hVar.f749e;
        int i11 = hVar.f746b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            hVar.z(0);
            ((D0) obj).d(i12 << 3, Long.valueOf(abstractC0752d0.u()));
            return true;
        }
        if (i13 == 1) {
            hVar.z(1);
            ((D0) obj).d((i12 << 3) | 1, Long.valueOf(abstractC0752d0.w()));
            return true;
        }
        if (i13 == 2) {
            ((D0) obj).d((i12 << 3) | 2, hVar.G());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                if (i10 != 0) {
                    return false;
                }
                throw new C2392c0("Protocol message end-group tag did not match expected tag.");
            }
            if (i13 != 5) {
                throw new C2383b0();
            }
            hVar.z(5);
            ((D0) obj).d(5 | (i12 << 3), Integer.valueOf(abstractC0752d0.x()));
            return true;
        }
        D0 a2 = D0.a();
        int i14 = i12 << 3;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new C2392c0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (hVar.F() != Integer.MAX_VALUE && q(i15, hVar, a2)) {
        }
        if ((i14 | 4) != hVar.f746b) {
            throw new C2392c0("Protocol message end-group tag did not match expected tag.");
        }
        if (a2.f31583e) {
            a2.f31583e = false;
        }
        ((D0) obj).d(i14 | 3, a2);
        return true;
    }

    public static final D0 r(Object obj) {
        T t9 = (T) obj;
        D0 d02 = t9.zzc;
        if (d02 != D0.f31578f) {
            return d02;
        }
        D0 a2 = D0.a();
        t9.zzc = a2;
        return a2;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2473l0
    public boolean a(Class cls) {
        switch (this.f31909a) {
            case 0:
                return T.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2473l0
    public C2553u0 b(Class cls) {
        switch (this.f31909a) {
            case 0:
                if (!T.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C2553u0) T.l(cls.asSubclass(T.class)).u(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2414e4
    public InterfaceC2414e4 c() {
        return new P(false);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2414e4
    public C2471k7 d(C2471k7 c2471k7, int i10, int i11) {
        byte[] bArr;
        int length;
        byte[] bArr2;
        if (i10 < 0 || i10 > i11 || i11 > (length = (bArr = c2471k7.f32480a).length) || i10 > i11 || i11 > length) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        if (i12 == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[i12];
            System.arraycopy(bArr, i10, bArr3, 0, i12);
            bArr2 = bArr3;
        }
        return new C2471k7(bArr2);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2490n
    public /* bridge */ /* synthetic */ Object e(String str, Provider provider) {
        switch (this.f31909a) {
            case 12:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 13:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            case 14:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            case 15:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            case 16:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
            case 17:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2479l6
    public M6 f(L6 l62) {
        int i10 = 29;
        switch (this.f31909a) {
            case 7:
                E6 e62 = AbstractC2382b.f32181a;
                String str = (String) l62.f31829a;
                if (!str.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str)));
                }
                try {
                    E e10 = (E) l62.f31831c;
                    M m6 = M.f31841a;
                    int i11 = AbstractC2570w.f32705a;
                    C2578w7 E10 = C2578w7.E(e10, M.f31841a);
                    if (E10.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C2596y7 x10 = E10.x();
                    if (x10.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger = new BigInteger(1, x10.y().L());
                    int bitLength = bigInteger.bitLength();
                    BigInteger bigInteger2 = new BigInteger(1, x10.z().L());
                    BigInteger bigInteger3 = W7.f32119e;
                    U7 u72 = new U7();
                    u72.f32090c = (V7) AbstractC2382b.f32187g.x(x10.x().w());
                    u72.f32089b = bigInteger2;
                    u72.a(bitLength);
                    u72.f32091d = AbstractC2382b.b((U5) l62.f31833e);
                    W7 b7 = u72.b();
                    C5066c c5066c = new C5066c(29);
                    c5066c.f56856b = b7;
                    c5066c.f56857c = bigInteger;
                    c5066c.f56858d = (Integer) l62.f31834f;
                    Z7 P5 = c5066c.P();
                    B9.q I10 = X7.I();
                    I10.f1752a = P5;
                    C2446i0 d7 = AbstractC2382b.d(E10.z());
                    C2446i0 d8 = AbstractC2382b.d(E10.A());
                    I10.f1754c = d7;
                    I10.f1755d = d8;
                    I10.f1753b = AbstractC2382b.d(E10.y());
                    C2446i0 d10 = AbstractC2382b.d(E10.B());
                    C2446i0 d11 = AbstractC2382b.d(E10.C());
                    I10.f1756e = d10;
                    I10.f1757f = d11;
                    I10.f1758g = AbstractC2382b.d(E10.D());
                    return I10.o();
                } catch (C2392c0 | IllegalArgumentException unused) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1PrivateKey failed");
                }
            case 8:
            default:
                E6 e63 = AbstractC2400d.f32234a;
                String str2 = (String) l62.f31829a;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ".concat(String.valueOf(str2)));
                }
                try {
                    E e11 = (E) l62.f31831c;
                    M m8 = M.f31841a;
                    int i12 = AbstractC2570w.f32705a;
                    C7 E11 = C7.E(e11, M.f31841a);
                    if (E11.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    E7 x11 = E11.x();
                    if (x11.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger4 = new BigInteger(1, x11.y().L());
                    int bitLength2 = bigInteger4.bitLength();
                    BigInteger bigInteger5 = new BigInteger(1, x11.z().L());
                    BigInteger bigInteger6 = d8.f32255g;
                    b8 b8Var = new b8();
                    Ve.a aVar = AbstractC2400d.f32240g;
                    b8Var.f32205c = (c8) aVar.x(x11.x().w());
                    b8Var.f32206d = (c8) aVar.x(x11.x().x());
                    b8Var.f32204b = bigInteger5;
                    b8Var.a(bitLength2);
                    b8Var.b(x11.x().y());
                    b8Var.f32208f = AbstractC2400d.b((U5) l62.f31833e);
                    d8 c2 = b8Var.c();
                    com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(i10);
                    iVar.f28677b = c2;
                    iVar.f28678c = bigInteger4;
                    iVar.f28679d = (Integer) l62.f31834f;
                    f8 U10 = iVar.U();
                    B9.q I11 = e8.I();
                    I11.f1752a = U10;
                    C2446i0 d12 = AbstractC2400d.d(E11.z());
                    C2446i0 d13 = AbstractC2400d.d(E11.A());
                    I11.f1754c = d12;
                    I11.f1755d = d13;
                    I11.f1753b = AbstractC2400d.d(E11.y());
                    C2446i0 d14 = AbstractC2400d.d(E11.B());
                    C2446i0 d15 = AbstractC2400d.d(E11.C());
                    I11.f1756e = d14;
                    I11.f1757f = d15;
                    I11.f1758g = AbstractC2400d.d(E11.D());
                    return I11.p();
                } catch (C2392c0 | IllegalArgumentException unused2) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssPrivateKey failed");
                }
            case 9:
                E6 e64 = AbstractC2400d.f32234a;
                String str3 = (String) l62.f31829a;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ".concat(String.valueOf(str3)));
                }
                try {
                    E e12 = (E) l62.f31831c;
                    M m10 = M.f31841a;
                    int i13 = AbstractC2570w.f32705a;
                    E7 A9 = E7.A(e12, M.f31841a);
                    if (A9.w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigInteger7 = new BigInteger(1, A9.y().L());
                    int bitLength3 = bigInteger7.bitLength();
                    BigInteger bigInteger8 = d8.f32255g;
                    b8 b8Var2 = new b8();
                    Ve.a aVar2 = AbstractC2400d.f32240g;
                    b8Var2.f32205c = (c8) aVar2.x(A9.x().w());
                    b8Var2.f32206d = (c8) aVar2.x(A9.x().x());
                    b8Var2.f32204b = new BigInteger(1, A9.z().L());
                    b8Var2.a(bitLength3);
                    b8Var2.b(A9.x().y());
                    b8Var2.f32208f = AbstractC2400d.b((U5) l62.f31833e);
                    d8 c4 = b8Var2.c();
                    com.google.android.gms.auth.api.signin.internal.i iVar2 = new com.google.android.gms.auth.api.signin.internal.i(i10);
                    iVar2.f28677b = c4;
                    iVar2.f28678c = bigInteger7;
                    iVar2.f28679d = (Integer) l62.f31834f;
                    return iVar2.U();
                } catch (C2392c0 | IllegalArgumentException unused3) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssPublicKey failed");
                }
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2414e4
    public byte g(C2471k7 c2471k7, int i10) {
        return c2471k7.b(i10);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2497n6
    public L6 h(M6 m6) {
        switch (this.f31909a) {
            case 6:
                X7 x72 = (X7) m6;
                E6 e62 = AbstractC2382b.f32181a;
                C2569v7 F5 = C2578w7.F();
                F5.b();
                ((C2578w7) F5.f31925b).H();
                C2596y7 c2 = AbstractC2382b.c(x72.f32133d);
                F5.b();
                ((C2578w7) F5.f31925b).I(c2);
                byte[] h6 = M6.h((BigInteger) x72.f32134e.f32377a);
                C c4 = E.f31594b;
                C J10 = E.J(0, h6.length, h6);
                F5.b();
                ((C2578w7) F5.f31925b).J(J10);
                byte[] h10 = M6.h((BigInteger) x72.f32135f.f32377a);
                C J11 = E.J(0, h10.length, h10);
                F5.b();
                ((C2578w7) F5.f31925b).K(J11);
                byte[] h11 = M6.h((BigInteger) x72.f32136g.f32377a);
                C J12 = E.J(0, h11.length, h11);
                F5.b();
                ((C2578w7) F5.f31925b).L(J12);
                byte[] h12 = M6.h((BigInteger) x72.f32137h.f32377a);
                C J13 = E.J(0, h12.length, h12);
                F5.b();
                ((C2578w7) F5.f31925b).M(J13);
                byte[] h13 = M6.h((BigInteger) x72.f32138i.f32377a);
                C J14 = E.J(0, h13.length, h13);
                F5.b();
                ((C2578w7) F5.f31925b).N(J14);
                byte[] h14 = M6.h((BigInteger) x72.f32139j.f32377a);
                C J15 = E.J(0, h14.length, h14);
                F5.b();
                ((C2578w7) F5.f31925b).O(J15);
                C c10 = ((C2578w7) F5.e()).c();
                U5 u52 = U5.f32067h;
                Z7 z72 = x72.f32133d;
                return L6.a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", c10, u52, AbstractC2382b.a(z72.f32150d.f32122c), z72.f32153g);
            case 7:
            default:
                e8 e8Var = (e8) m6;
                E6 e63 = AbstractC2400d.f32234a;
                B7 F8 = C7.F();
                F8.b();
                ((C7) F8.f31925b).H();
                E7 c11 = AbstractC2400d.c(e8Var.f32302d);
                F8.b();
                ((C7) F8.f31925b).I(c11);
                byte[] h15 = M6.h((BigInteger) e8Var.f32303e.f32377a);
                C c12 = E.f31594b;
                C J16 = E.J(0, h15.length, h15);
                F8.b();
                ((C7) F8.f31925b).J(J16);
                byte[] h16 = M6.h((BigInteger) e8Var.f32304f.f32377a);
                C J17 = E.J(0, h16.length, h16);
                F8.b();
                ((C7) F8.f31925b).K(J17);
                byte[] h17 = M6.h((BigInteger) e8Var.f32305g.f32377a);
                C J18 = E.J(0, h17.length, h17);
                F8.b();
                ((C7) F8.f31925b).L(J18);
                byte[] h18 = M6.h((BigInteger) e8Var.f32306h.f32377a);
                C J19 = E.J(0, h18.length, h18);
                F8.b();
                ((C7) F8.f31925b).M(J19);
                byte[] h19 = M6.h((BigInteger) e8Var.f32307i.f32377a);
                C J20 = E.J(0, h19.length, h19);
                F8.b();
                ((C7) F8.f31925b).N(J20);
                byte[] h20 = M6.h((BigInteger) e8Var.f32308j.f32377a);
                C J21 = E.J(0, h20.length, h20);
                F8.b();
                ((C7) F8.f31925b).O(J21);
                C c13 = ((C7) F8.e()).c();
                U5 u53 = U5.f32067h;
                f8 f8Var = e8Var.f32302d;
                return L6.a("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", c13, u53, AbstractC2400d.a(f8Var.f32330d.f32258c), f8Var.f32333g);
            case 8:
                f8 f8Var2 = (f8) m6;
                return L6.a("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", AbstractC2400d.c(f8Var2).c(), U5.f32068i, AbstractC2400d.a(f8Var2.f32330d.f32258c), f8Var2.f32333g);
        }
    }

    public D3 k(Application application, B9.g gVar) {
        D3 d32;
        synchronized (this) {
            try {
                d32 = f31904j;
                if (d32 == null) {
                    d32 = new D3();
                    d32.f31585a = application;
                    d32.f31586b = gVar;
                    d32.f31587c = AbstractC4453d.a();
                }
                if (f31904j == null) {
                    f31904j = d32;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d32;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ca -> B:17:0x004f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(int r19, long r20, long r22, double r24, kotlin.jvm.functions.Function1 r26, Cj.c r27) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.P.l(int, long, long, double, kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bb, code lost:
    
        if (dl.J.l(r7, r1) != r3) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00bb -> B:11:0x003f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(kotlin.jvm.functions.Function1 r18, long r19, long r21, double r23, kotlin.jvm.functions.Function1 r25, Cj.c r26) {
        /*
            Method dump skipped, instructions count: 192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.P.o(kotlin.jvm.functions.Function1, long, long, double, kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    public /* synthetic */ P(boolean z5) {
        this.f31909a = 27;
    }
}
