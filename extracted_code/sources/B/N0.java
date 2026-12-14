package B;

import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import nf.C4430a;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import r0.AbstractC4681f;

/* loaded from: classes3.dex */
public abstract class N0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0157q0 f1055a = new C0157q0(1);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f1056b = LazyKt.a(kotlin.j.f50884b, new K0(0));

    public static final void a(I0 i02, E0 e02, Object obj, Object obj2, A a2, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(867041821);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(i02) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(e02) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(obj) : c3507s.h(obj) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(obj2) : c3507s.h(obj2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s.f(a2) : c3507s.h(a2) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (!c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            c3507s.Q();
        } else if (i02.h()) {
            e02.i(obj, obj2, a2);
        } else {
            e02.j(obj2, a2);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(i02, e02, obj, obj2, a2, i10, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v7, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final B0 b(I0 i02, Q0 q02, String str, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        A0 a02;
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean f6 = ((C3507s) interfaceC3500o).f(i02);
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (f6 || K5 == w6) {
            K5 = new B0(i02, q02, str);
            c3507s.g0(K5);
        }
        B0 b0 = (B0) K5;
        boolean f10 = c3507s.f(i02) | c3507s.h(b0);
        Object K9 = c3507s.K();
        if (f10 || K9 == w6) {
            K9 = new M(3, i02, b0);
            c3507s.g0(K9);
        }
        C3474b.d(b0, (Function1) K9, c3507s);
        if (i02.h() && (a02 = (A0) ((h0.H0) b0.f966b).getValue()) != null) {
            I0 i03 = b0.f967c;
            a02.f961a.i(a02.f963c.invoke(i03.f().b()), a02.f963c.invoke(i03.f().a()), (A) a02.f962b.invoke(i03.f()));
        }
        return b0;
    }

    public static final E0 c(I0 i02, Object obj, Object obj2, A a2, Q0 q02, InterfaceC3500o interfaceC3500o, int i10) {
        boolean f6 = ((C3507s) interfaceC3500o).f(i02);
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (f6 || K5 == w6) {
            AbstractC4681f j10 = C4430a.j();
            Function1 e10 = j10 != null ? j10.e() : null;
            AbstractC4681f n = C4430a.n(j10);
            try {
                AbstractC0159s abstractC0159s = (AbstractC0159s) q02.f1066a.invoke(obj2);
                abstractC0159s.d();
                E0 e02 = new E0(i02, obj, abstractC0159s, q02);
                C4430a.r(j10, n, e10);
                c3507s.g0(e02);
                K5 = e02;
            } catch (Throwable th2) {
                C4430a.r(j10, n, e10);
                throw th2;
            }
        }
        E0 e03 = (E0) K5;
        a(i02, e03, obj, obj2, a2, c3507s, 0);
        boolean f10 = c3507s.f(i02) | c3507s.f(e03);
        Object K9 = c3507s.K();
        if (f10 || K9 == w6) {
            K9 = new M(4, i02, e03);
            c3507s.g0(K9);
        }
        C3474b.d(e03, (Function1) K9, c3507s);
        return e03;
    }

    public static final I0 d(O0 o02, String str, InterfaceC3500o interfaceC3500o, int i10) {
        int i11 = (i10 & 14) ^ 6;
        boolean z5 = true;
        boolean z6 = (i11 > 4 && ((C3507s) interfaceC3500o).f(o02)) || (i10 & 6) == 4;
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        Object obj = C3498n.f45850a;
        Continuation continuation = null;
        if (z6 || K5 == obj) {
            AbstractC4681f j10 = C4430a.j();
            Function1 e10 = j10 != null ? j10.e() : null;
            AbstractC4681f n = C4430a.n(j10);
            try {
                Object i02 = new I0(o02, null, str);
                C4430a.r(j10, n, e10);
                c3507s.g0(i02);
                K5 = i02;
            } catch (Throwable th2) {
                C4430a.r(j10, n, e10);
                throw th2;
            }
        }
        I0 i03 = (I0) K5;
        if (o02 instanceof C0143j0) {
            c3507s.W(-1357588631);
            C0143j0 c0143j0 = (C0143j0) o02;
            Object value = ((h0.H0) c0143j0.f1203c).getValue();
            Object value2 = ((h0.H0) c0143j0.f1202b).getValue();
            if ((i11 <= 4 || !c3507s.f(o02)) && (i10 & 6) != 4) {
                z5 = false;
            }
            Object K9 = c3507s.K();
            if (z5 || K9 == obj) {
                K9 = new A.F(o02, continuation, 1);
                c3507s.g0(K9);
            }
            C3474b.g(value, value2, (Function2) K9, c3507s);
            c3507s.p(false);
        } else {
            c3507s.W(-1357127072);
            i03.a(o02.D2(), c3507s, 0);
            c3507s.p(false);
        }
        boolean f6 = c3507s.f(i03);
        Object K10 = c3507s.K();
        if (f6 || K10 == obj) {
            K10 = new J0(i03, 0);
            c3507s.g0(K10);
        }
        C3474b.d(i03, (Function1) K10, c3507s);
        return i03;
    }

    public static final I0 e(Object obj, String str, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (K5 == w6) {
            K5 = new I0(new S(obj), null, str);
            c3507s.g0(K5);
        }
        I0 i02 = (I0) K5;
        i02.a(obj, c3507s, (i10 & 8) | 48 | (i10 & 14));
        Object K9 = c3507s.K();
        if (K9 == w6) {
            K9 = new J0(i02, 1);
            c3507s.g0(K9);
        }
        C3474b.d(i02, (Function1) K9, c3507s);
        return i02;
    }
}
