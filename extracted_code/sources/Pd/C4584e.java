package pd;

import Ad.A;
import Ad.B;
import Ad.C0079a;
import Ad.C0080b;
import Ad.C0081c;
import Ad.C0082d;
import Ad.C0083e;
import Ad.C0084f;
import Ad.C0085g;
import Ad.C0086h;
import Ad.C0088j;
import Ad.C0090l;
import Ad.C0095q;
import Ad.C0097t;
import Ad.C0100w;
import Ad.C0101x;
import Ad.C0103z;
import Ad.D;
import Ad.E;
import Ad.F;
import Ad.G;
import Ad.H;
import Ad.I;
import Ad.J;
import Ad.L;
import Ad.O;
import Ad.P;
import Ad.Q;
import Ad.T;
import Ad.l0;
import Ad.m0;
import Ad.n0;
import Ad.o0;
import Ad.p0;
import Ad.q0;
import Ad.r;
import Ad.t0;
import Ad.u0;
import Ad.v0;
import Bd.s;
import Bd.t;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ji.y;
import od.InterfaceC4504i;
import vd.C5055c;
import vd.k;

/* renamed from: pd.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4584e extends y {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53962c = 9;

    public /* synthetic */ C4584e(Class cls) {
        super(cls);
    }

    @Override // ji.y
    public final void A(AbstractC2606a abstractC2606a) {
        switch (this.f53962c) {
            case 0:
                C0088j c0088j = (C0088j) abstractC2606a;
                new i().f().A(c0088j.o());
                k[] kVarArr = {new C4583d(10, InterfaceC4504i.class)};
                HashMap hashMap = new HashMap();
                for (k kVar : kVarArr) {
                    Class cls = kVar.f56805a;
                    if (hashMap.containsKey(cls)) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    hashMap.put(cls, kVar);
                }
                if (kVarArr.length > 0) {
                    Class cls2 = kVarArr[0].f56805a;
                }
                Collections.unmodifiableMap(hashMap);
                T p10 = c0088j.p();
                if (p10.p() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f.p(p10.q());
                t.a(c0088j.o().p());
                return;
            case 1:
                C0097t c0097t = (C0097t) abstractC2606a;
                t.a(c0097t.o());
                if (c0097t.p().o() != 12 && c0097t.p().o() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                t.a(((C0103z) abstractC2606a).n());
                return;
            case 3:
                t.a(((D) abstractC2606a).n());
                return;
            case 4:
                return;
            case 5:
                return;
            case 6:
                q0 q0Var = (q0) abstractC2606a;
                if (q0Var.p().isEmpty() || !q0Var.q()) {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
                return;
            case 7:
                return;
            case 8:
                H h6 = (H) abstractC2606a;
                if (h6.n() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + h6.n() + ". Valid keys must have 64 bytes.");
            case 9:
                C0082d c0082d = (C0082d) abstractC2606a;
                f.o(c0082d.p());
                if (c0082d.o() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                return;
            default:
                T t9 = (T) abstractC2606a;
                if (t9.p() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f.p(t9.q());
                return;
        }
    }

    @Override // ji.y
    public final AbstractC2606a g(AbstractC2606a abstractC2606a) {
        switch (this.f53962c) {
            case 0:
                C0088j c0088j = (C0088j) abstractC2606a;
                C0090l c0090l = (C0090l) new i().f().g(c0088j.o());
                k[] kVarArr = {new C4583d(10, InterfaceC4504i.class)};
                HashMap hashMap = new HashMap();
                for (k kVar : kVarArr) {
                    Class cls = kVar.f56805a;
                    if (hashMap.containsKey(cls)) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    hashMap.put(cls, kVar);
                }
                if (kVarArr.length > 0) {
                    Class cls2 = kVarArr[0].f56805a;
                }
                Collections.unmodifiableMap(hashMap);
                T p10 = c0088j.p();
                P u = Q.u();
                u.g();
                u.f(p10.q());
                byte[] a2 = s.a(p10.p());
                u.e(AbstractC2615j.r(0, a2.length, a2));
                Q q5 = (Q) u.a();
                C0085g t9 = C0086h.t();
                t9.e(c0090l);
                t9.f(q5);
                t9.g();
                return (C0086h) t9.a();
            case 1:
                C0097t c0097t = (C0097t) abstractC2606a;
                C0095q t10 = r.t();
                byte[] a10 = s.a(c0097t.o());
                t10.e(AbstractC2615j.r(0, a10.length, a10));
                t10.f(c0097t.p());
                t10.g();
                return (r) t10.a();
            case 2:
                C0100w q10 = C0101x.q();
                byte[] a11 = s.a(((C0103z) abstractC2606a).n());
                C2613h r5 = AbstractC2615j.r(0, a11.length, a11);
                q10.c();
                C0101x.n((C0101x) q10.f32986b, r5);
                q10.c();
                C0101x.m((C0101x) q10.f32986b);
                return (C0101x) q10.a();
            case 3:
                A r6 = B.r();
                byte[] a12 = s.a(((D) abstractC2606a).n());
                r6.e(AbstractC2615j.r(0, a12.length, a12));
                r6.f();
                return (B) r6.a();
            case 4:
                I r7 = J.r();
                r7.f();
                byte[] a13 = s.a(32);
                r7.e(AbstractC2615j.r(0, a13.length, a13));
                return (J) r7.a();
            case 5:
                l0 r10 = m0.r();
                r10.e((n0) abstractC2606a);
                r10.f();
                return (m0) r10.a();
            case 6:
                o0 r11 = p0.r();
                r11.e((q0) abstractC2606a);
                r11.f();
                return (p0) r11.a();
            case 7:
                t0 r12 = u0.r();
                r12.f();
                byte[] a14 = s.a(32);
                r12.e(AbstractC2615j.r(0, a14.length, a14));
                return (u0) r12.a();
            case 8:
                E q11 = F.q();
                byte[] a15 = s.a(((H) abstractC2606a).n());
                C2613h r13 = AbstractC2615j.r(0, a15.length, a15);
                q11.c();
                F.n((F) q11.f32986b, r13);
                q11.c();
                F.m((F) q11.f32986b);
                return (F) q11.a();
            case 9:
                C0082d c0082d = (C0082d) abstractC2606a;
                C0079a t11 = C0080b.t();
                t11.g();
                byte[] a16 = s.a(c0082d.o());
                t11.e(AbstractC2615j.r(0, a16.length, a16));
                t11.f(c0082d.p());
                return (C0080b) t11.a();
            default:
                T t12 = (T) abstractC2606a;
                P u6 = Q.u();
                u6.g();
                u6.f(t12.q());
                byte[] a17 = s.a(t12.p());
                u6.e(AbstractC2615j.r(0, a17.length, a17));
                return (Q) u6.a();
        }
    }

    @Override // ji.y
    public Map t() {
        switch (this.f53962c) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("AES128_CTR_HMAC_SHA256", f.k(16, 16, 1));
                hashMap.put("AES128_CTR_HMAC_SHA256_RAW", f.k(16, 16, 3));
                hashMap.put("AES256_CTR_HMAC_SHA256", f.k(32, 32, 1));
                hashMap.put("AES256_CTR_HMAC_SHA256_RAW", f.k(32, 32, 3));
                return Collections.unmodifiableMap(hashMap);
            case 1:
                HashMap hashMap2 = new HashMap();
                hashMap2.put("AES128_EAX", f.j(16, 1));
                hashMap2.put("AES128_EAX_RAW", f.j(16, 3));
                hashMap2.put("AES256_EAX", f.j(32, 1));
                hashMap2.put("AES256_EAX_RAW", f.j(32, 3));
                return Collections.unmodifiableMap(hashMap2);
            case 2:
                HashMap hashMap3 = new HashMap();
                hashMap3.put("AES128_GCM", f.l(16, 1));
                hashMap3.put("AES128_GCM_RAW", f.l(16, 3));
                hashMap3.put("AES256_GCM", f.l(32, 1));
                hashMap3.put("AES256_GCM_RAW", f.l(32, 3));
                return Collections.unmodifiableMap(hashMap3);
            case 3:
                HashMap hashMap4 = new HashMap();
                hashMap4.put("AES128_GCM_SIV", f.m(16, 1));
                hashMap4.put("AES128_GCM_SIV_RAW", f.m(16, 3));
                hashMap4.put("AES256_GCM_SIV", f.m(32, 1));
                hashMap4.put("AES256_GCM_SIV_RAW", f.m(32, 3));
                return Collections.unmodifiableMap(hashMap4);
            case 4:
                HashMap hashMap5 = new HashMap();
                hashMap5.put("CHACHA20_POLY1305", new C5055c(L.n(), 1));
                hashMap5.put("CHACHA20_POLY1305_RAW", new C5055c(L.n(), 3));
                return Collections.unmodifiableMap(hashMap5);
            case 5:
            case 6:
            default:
                return super.t();
            case 7:
                HashMap hashMap6 = new HashMap();
                hashMap6.put("XCHACHA20_POLY1305", new C5055c(v0.n(), 1));
                hashMap6.put("XCHACHA20_POLY1305_RAW", new C5055c(v0.n(), 3));
                return Collections.unmodifiableMap(hashMap6);
            case 8:
                HashMap hashMap7 = new HashMap();
                G o3 = H.o();
                o3.c();
                H.m((H) o3.f32986b);
                hashMap7.put("AES256_SIV", new C5055c((H) o3.a(), 1));
                G o10 = H.o();
                o10.c();
                H.m((H) o10.f32986b);
                hashMap7.put("AES256_SIV_RAW", new C5055c((H) o10.a(), 3));
                return Collections.unmodifiableMap(hashMap7);
            case 9:
                HashMap hashMap8 = new HashMap();
                C0081c q5 = C0082d.q();
                q5.c();
                C0082d.m((C0082d) q5.f32986b);
                C0083e p10 = C0084f.p();
                p10.c();
                C0084f.m((C0084f) p10.f32986b);
                C0084f c0084f = (C0084f) p10.a();
                q5.c();
                C0082d.n((C0082d) q5.f32986b, c0084f);
                hashMap8.put("AES_CMAC", new C5055c((C0082d) q5.a(), 1));
                C0081c q10 = C0082d.q();
                q10.c();
                C0082d.m((C0082d) q10.f32986b);
                C0083e p11 = C0084f.p();
                p11.c();
                C0084f.m((C0084f) p11.f32986b);
                C0084f c0084f2 = (C0084f) p11.a();
                q10.c();
                C0082d.n((C0082d) q10.f32986b, c0084f2);
                hashMap8.put("AES256_CMAC", new C5055c((C0082d) q10.a(), 1));
                C0081c q11 = C0082d.q();
                q11.c();
                C0082d.m((C0082d) q11.f32986b);
                C0083e p12 = C0084f.p();
                p12.c();
                C0084f.m((C0084f) p12.f32986b);
                C0084f c0084f3 = (C0084f) p12.a();
                q11.c();
                C0082d.n((C0082d) q11.f32986b, c0084f3);
                hashMap8.put("AES256_CMAC_RAW", new C5055c((C0082d) q11.a(), 3));
                return Collections.unmodifiableMap(hashMap8);
            case 10:
                HashMap hashMap9 = new HashMap();
                O o11 = O.SHA256;
                hashMap9.put("HMAC_SHA256_128BITTAG", f.n(32, 16, o11, 1));
                hashMap9.put("HMAC_SHA256_128BITTAG_RAW", f.n(32, 16, o11, 3));
                hashMap9.put("HMAC_SHA256_256BITTAG", f.n(32, 32, o11, 1));
                hashMap9.put("HMAC_SHA256_256BITTAG_RAW", f.n(32, 32, o11, 3));
                O o12 = O.SHA512;
                hashMap9.put("HMAC_SHA512_128BITTAG", f.n(64, 16, o12, 1));
                hashMap9.put("HMAC_SHA512_128BITTAG_RAW", f.n(64, 16, o12, 3));
                hashMap9.put("HMAC_SHA512_256BITTAG", f.n(64, 32, o12, 1));
                hashMap9.put("HMAC_SHA512_256BITTAG_RAW", f.n(64, 32, o12, 3));
                hashMap9.put("HMAC_SHA512_512BITTAG", f.n(64, 64, o12, 1));
                hashMap9.put("HMAC_SHA512_512BITTAG_RAW", f.n(64, 64, o12, 3));
                return Collections.unmodifiableMap(hashMap9);
        }
    }

    @Override // ji.y
    public final AbstractC2606a u(AbstractC2615j abstractC2615j) {
        switch (this.f53962c) {
            case 0:
                return C0088j.r(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 1:
                return C0097t.r(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 2:
                return C0103z.p(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 3:
                return D.p(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 4:
                return L.o(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 5:
                return n0.p(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 6:
                return q0.r(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 7:
                return v0.o(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 8:
                return H.p(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            case 9:
                return C0082d.r(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
            default:
                return T.s(abstractC2615j, com.google.crypto.tink.shaded.protobuf.r.a());
        }
    }

    public C4584e(f fVar, byte b7, boolean z5) {
        super(n0.class);
    }

    public C4584e(f fVar, byte b7, byte b8) {
        super(q0.class);
    }

    public C4584e(f fVar, char c2) {
        super(C0103z.class);
    }

    public C4584e(f fVar, byte b7) {
        super(C0097t.class);
    }

    public C4584e(f fVar, int i10) {
        super(D.class);
    }

    public C4584e(f fVar, short s6) {
        super(L.class);
    }

    public C4584e(f fVar, byte b7, char c2) {
        super(v0.class);
    }

    public C4584e(f fVar, byte b7, int i10) {
        super(H.class);
    }

    public C4584e(f fVar) {
        super(C0088j.class);
    }

    public C4584e(f fVar, byte b7, short s6) {
        super(T.class);
    }
}
