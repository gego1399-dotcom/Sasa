package L;

import B.C0132e;
import Q0.Z;
import com.google.android.recaptcha.internal.I7;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.P0;
import h0.W;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import p0.C4557b;
import q0.AbstractC4625h;
import q0.AbstractC4628k;
import q0.C4621d;
import q0.InterfaceC4620c;
import q0.InterfaceC4623f;
import r0.AbstractC4681f;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final I3.d f9497a = new I3.d(2);

    public static final void a(Function0 function0, InterfaceC4837r interfaceC4837r, z zVar, K.m mVar, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1055276397);
        int i11 = (c3507s.h(function0) ? 4 : 2) | i10 | (c3507s.f(interfaceC4837r) ? 32 : 16) | (c3507s.f(zVar) ? 256 : 128) | (c3507s.f(mVar) ? 2048 : 1024);
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            c(p0.h.d(-933153643, new androidx.compose.foundation.lazy.layout.d(zVar, interfaceC4837r, mVar, androidx.compose.runtime.d.l(function0, c3507s)), c3507s), c3507s, 6);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new G7.a(function0, interfaceC4837r, zVar, mVar, i10, 3);
        }
    }

    public static final void b(Object obj, int i10, v vVar, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i11) {
        int i12;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(872548579);
        if ((i11 & 6) == 0) {
            i12 = (c3507s.h(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c3507s.d(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c3507s.h(vVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s.h(c4557b) ? 2048 : 1024;
        }
        if (c3507s.N(i12 & 1, (i12 & 1171) != 1170)) {
            boolean f6 = c3507s.f(obj) | c3507s.f(vVar);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (f6 || K5 == w6) {
                K5 = new u(obj, vVar);
                c3507s.g0(K5);
            }
            u uVar = (u) K5;
            uVar.f9502c = i10;
            InterfaceC3475b0 interfaceC3475b0 = uVar.f9506g;
            h0.C c2 = Z.f12593a;
            u uVar2 = (u) c3507s.j(c2);
            AbstractC4681f j10 = C4430a.j();
            Function1 e10 = j10 != null ? j10.e() : null;
            AbstractC4681f n = C4430a.n(j10);
            try {
                if (uVar2 != ((u) ((H0) interfaceC3475b0).getValue())) {
                    ((H0) interfaceC3475b0).setValue(uVar2);
                    if (uVar.f9503d > 0) {
                        u uVar3 = uVar.f9504e;
                        if (uVar3 != null) {
                            uVar3.b();
                        }
                        if (uVar2 != null) {
                            uVar2.a();
                        } else {
                            uVar2 = null;
                        }
                        uVar.f9504e = uVar2;
                    }
                }
                Unit unit = Unit.INSTANCE;
                C4430a.r(j10, n, e10);
                boolean f10 = c3507s.f(uVar);
                Object K9 = c3507s.K();
                if (f10 || K9 == w6) {
                    K9 = new B9.e(16, uVar);
                    c3507s.g0(K9);
                }
                C3474b.d(uVar, (Function1) K9, c3507s);
                C3474b.a(c2.a(uVar), c4557b, c3507s, ((i12 >> 6) & 112) | 8);
            } catch (Throwable th2) {
                C4430a.r(j10, n, e10);
                throw th2;
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I9.n(obj, i10, vVar, c4557b, i11);
        }
    }

    public static final void c(C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-709502251);
        if (c3507s.N(i10 & 1, (i10 & 3) != 2)) {
            P0 p02 = AbstractC4625h.f54237a;
            InterfaceC4623f interfaceC4623f = (InterfaceC4623f) c3507s.j(p02);
            C4621d f6 = AbstractC4628k.f(c3507s);
            Object[] objArr = {interfaceC4623f};
            I7 i72 = new I7(new Aj.c(7, (byte) 0), new B.M(19, interfaceC4623f, f6));
            boolean h6 = c3507s.h(interfaceC4623f) | c3507s.h(f6);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new C0132e(9, interfaceC4623f, f6);
                c3507s.g0(K5);
            }
            G g8 = (G) AbstractC4628k.d(objArr, i72, (Function0) K5, c3507s, 0);
            C3474b.a(p02.a(g8), p0.h.d(-412824043, new C0571n(1, c4557b, g8), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H(c4557b, i10, 0);
        }
    }

    public static final void d(K.j jVar, Object obj, int i10, Object obj2, InterfaceC3500o interfaceC3500o, int i11) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1439843069);
        int i12 = (c3507s.f(jVar) ? 4 : 2) | i11 | (c3507s.f(obj) ? 32 : 16) | (c3507s.d(i10) ? 256 : 128) | (c3507s.f(obj2) ? 2048 : 1024);
        if (c3507s.N(i12 & 1, (i12 & 1171) != 1170)) {
            ((InterfaceC4620c) obj).b(obj2, p0.h.d(980966366, new C0574q(i10, jVar, obj2), c3507s), c3507s, 48);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(jVar, obj, i10, obj2, i11);
        }
    }

    public static final int e(int i10, j0.e eVar) {
        int i11 = eVar.f49737c - 1;
        int i12 = 0;
        while (i12 < i11) {
            int i13 = ((i11 - i12) / 2) + i12;
            Object[] objArr = eVar.f49735a;
            int i14 = ((C0564g) objArr[i13]).f9464a;
            if (i14 != i10) {
                if (i14 < i10) {
                    i12 = i13 + 1;
                    if (i10 < ((C0564g) objArr[i12]).f9464a) {
                    }
                } else {
                    i11 = i13 - 1;
                }
            }
            return i13;
        }
        return i12;
    }

    public static final int f(int i10, K.j jVar, Object obj) {
        int a2;
        return (obj == null || jVar.c() == 0 || (i10 < jVar.c() && Intrinsics.areEqual(obj, jVar.d(i10))) || (a2 = jVar.f8685d.a(obj)) == -1) ? i10 : a2;
    }
}
