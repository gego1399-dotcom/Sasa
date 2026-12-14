package pd;

import Ad.B;
import Ad.C;
import Ad.C0080b;
import Ad.C0082d;
import Ad.C0084f;
import Ad.C0086h;
import Ad.C0087i;
import Ad.C0088j;
import Ad.C0091m;
import Ad.C0092n;
import Ad.C0093o;
import Ad.C0094p;
import Ad.C0096s;
import Ad.C0097t;
import Ad.C0098u;
import Ad.C0099v;
import Ad.C0101x;
import Ad.C0102y;
import Ad.C0103z;
import Ad.D;
import Ad.F;
import Ad.J;
import Ad.O;
import Ad.Q;
import Ad.S;
import Ad.T;
import Ad.U;
import Ad.V;
import Ad.X;
import Ad.m0;
import Ad.p0;
import Ad.u0;
import Bd.n;
import Bd.t;
import O4.M;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.r;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import ji.y;
import od.InterfaceC4504i;
import vd.C5055c;
import vd.k;

/* loaded from: classes.dex */
public final class f extends M {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f53963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Class cls, k[] kVarArr, int i10) {
        super(cls, kVarArr);
        this.f53963d = i10;
    }

    public static C5055c j(int i10, int i11) {
        C0096s q5 = C0097t.q();
        q5.c();
        C0097t.n((C0097t) q5.f32986b, i10);
        C0098u p10 = C0099v.p();
        p10.c();
        C0099v.m((C0099v) p10.f32986b);
        C0099v c0099v = (C0099v) p10.a();
        q5.c();
        C0097t.m((C0097t) q5.f32986b, c0099v);
        return new C5055c((C0097t) q5.a(), i11);
    }

    public static C5055c k(int i10, int i11, int i12) {
        C0091m r5 = C0092n.r();
        C0093o p10 = C0094p.p();
        p10.c();
        C0094p.m((C0094p) p10.f32986b);
        C0094p c0094p = (C0094p) p10.a();
        r5.c();
        C0092n.m((C0092n) r5.f32986b, c0094p);
        r5.c();
        C0092n.n((C0092n) r5.f32986b, i10);
        C0092n c0092n = (C0092n) r5.a();
        S r6 = T.r();
        U r7 = V.r();
        r7.c();
        V.m((V) r7.f32986b, O.SHA256);
        r7.c();
        V.n((V) r7.f32986b, i11);
        V v10 = (V) r7.a();
        r6.c();
        T.m((T) r6.f32986b, v10);
        r6.c();
        T.n((T) r6.f32986b, 32);
        T t9 = (T) r6.a();
        C0087i q5 = C0088j.q();
        q5.c();
        C0088j.m((C0088j) q5.f32986b, c0092n);
        q5.c();
        C0088j.n((C0088j) q5.f32986b, t9);
        return new C5055c((C0088j) q5.a(), i12);
    }

    public static C5055c l(int i10, int i11) {
        C0102y o3 = C0103z.o();
        o3.c();
        C0103z.m((C0103z) o3.f32986b, i10);
        return new C5055c((C0103z) o3.a(), i11);
    }

    public static C5055c m(int i10, int i11) {
        C o3 = D.o();
        o3.c();
        D.m((D) o3.f32986b, i10);
        return new C5055c((D) o3.a(), i11);
    }

    public static C5055c n(int i10, int i11, O o3, int i12) {
        S r5 = T.r();
        U r6 = V.r();
        r6.c();
        V.m((V) r6.f32986b, o3);
        r6.c();
        V.n((V) r6.f32986b, i11);
        V v10 = (V) r6.a();
        r5.c();
        T.m((T) r5.f32986b, v10);
        r5.c();
        T.n((T) r5.f32986b, i10);
        return new C5055c((T) r5.a(), i12);
    }

    public static void o(C0084f c0084f) {
        if (c0084f.o() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c0084f.o() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    public static void p(V v10) {
        if (v10.q() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int ordinal = v10.p().ordinal();
        if (ordinal == 1) {
            if (v10.q() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 2) {
            if (v10.q() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 3) {
            if (v10.q() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (ordinal == 4) {
            if (v10.q() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (ordinal != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (v10.q() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // O4.M
    public int c() {
        switch (this.f53963d) {
            case 0:
                return 2;
            case 2:
                return 2;
            case 10:
                return 2;
            default:
                return super.c();
        }
    }

    @Override // O4.M
    public final String d() {
        switch (this.f53963d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 5:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case 6:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case 7:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            case 8:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
            case 9:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // O4.M
    public final y f() {
        switch (this.f53963d) {
            case 0:
                return new C4584e(this);
            case 1:
                return new C4584e(this, (byte) 0);
            case 2:
                return new C4584e(this, (char) 0);
            case 3:
                return new C4584e(this, 0);
            case 4:
                return new C4584e(this, (short) 0);
            case 5:
                return new C4584e(this, (byte) 0, false);
            case 6:
                return new C4584e(this, (byte) 0, (byte) 0);
            case 7:
                return new C4584e(this, (byte) 0, (char) 0);
            case 8:
                return new C4584e(this, (byte) 0, 0);
            case 9:
                return new C4584e(C0082d.class);
            default:
                return new C4584e(this, (byte) 0, (short) 0);
        }
    }

    @Override // O4.M
    public final X g() {
        switch (this.f53963d) {
        }
        return X.SYMMETRIC;
    }

    @Override // O4.M
    public final AbstractC2606a h(AbstractC2615j abstractC2615j) {
        switch (this.f53963d) {
            case 0:
                return C0086h.u(abstractC2615j, r.a());
            case 1:
                return Ad.r.u(abstractC2615j, r.a());
            case 2:
                return C0101x.r(abstractC2615j, r.a());
            case 3:
                return B.s(abstractC2615j, r.a());
            case 4:
                return J.s(abstractC2615j, r.a());
            case 5:
                return m0.s(abstractC2615j, r.a());
            case 6:
                return p0.s(abstractC2615j, r.a());
            case 7:
                return u0.s(abstractC2615j, r.a());
            case 8:
                return F.r(abstractC2615j, r.a());
            case 9:
                return C0080b.u(abstractC2615j, r.a());
            default:
                return Q.v(abstractC2615j, r.a());
        }
    }

    @Override // O4.M
    public final void i(AbstractC2606a abstractC2606a) {
        switch (this.f53963d) {
            case 0:
                C0086h c0086h = (C0086h) abstractC2606a;
                t.c(c0086h.s());
                k[] kVarArr = {new g(n.class)};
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
                i.j(c0086h.q());
                k[] kVarArr2 = {new C4583d(10, InterfaceC4504i.class)};
                HashMap hashMap2 = new HashMap();
                k kVar2 = kVarArr2[0];
                Class cls3 = kVar2.f56805a;
                if (hashMap2.containsKey(cls3)) {
                    throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                }
                hashMap2.put(cls3, kVar2);
                Class cls4 = kVarArr2[0].f56805a;
                Collections.unmodifiableMap(hashMap2);
                Q r5 = c0086h.r();
                t.c(r5.t());
                if (r5.r().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                p(r5.s());
                return;
            case 1:
                Ad.r rVar = (Ad.r) abstractC2606a;
                t.c(rVar.s());
                t.a(rVar.q().size());
                if (rVar.r().o() != 12 && rVar.r().o() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                C0101x c0101x = (C0101x) abstractC2606a;
                t.c(c0101x.p());
                t.a(c0101x.o().size());
                return;
            case 3:
                B b7 = (B) abstractC2606a;
                t.c(b7.q());
                t.a(b7.p().size());
                return;
            case 4:
                J j10 = (J) abstractC2606a;
                t.c(j10.q());
                if (j10.p().size() != 32) {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 5:
                t.c(((m0) abstractC2606a).q());
                return;
            case 6:
                t.c(((p0) abstractC2606a).q());
                return;
            case 7:
                u0 u0Var = (u0) abstractC2606a;
                t.c(u0Var.q());
                if (u0Var.p().size() != 32) {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 8:
                F f6 = (F) abstractC2606a;
                t.c(f6.p());
                if (f6.o().size() == 64) {
                    return;
                }
                throw new InvalidKeyException("invalid key size: " + f6.o().size() + ". Valid keys must have 64 bytes.");
            case 9:
                C0080b c0080b = (C0080b) abstractC2606a;
                t.c(c0080b.s());
                if (c0080b.q().size() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                o(c0080b.r());
                return;
            default:
                Q q5 = (Q) abstractC2606a;
                t.c(q5.t());
                if (q5.r().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                p(q5.s());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f() {
        super(Q.class, new C4583d(10, InterfaceC4504i.class));
        this.f53963d = 10;
    }
}
