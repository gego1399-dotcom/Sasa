package androidx.compose.runtime;

import Aj.k;
import Aj.l;
import S4.j;
import T0.m1;
import com.google.android.recaptcha.internal.C2565v3;
import com.google.firebase.messaging.C2637g;
import gl.InterfaceC3447i;
import gl.j0;
import h0.C0;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.E0;
import h0.F;
import h0.I0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.J0;
import h0.K0;
import h0.W;
import h0.r;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public abstract class d {
    public static final InterfaceC3475b0 a(InterfaceC3447i interfaceC3447i, Object obj, k kVar, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        if ((i11 & 2) != 0) {
            kVar = l.f841a;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        boolean h6 = c3507s.h(kVar) | c3507s.h(interfaceC3447i);
        Object K5 = c3507s.K();
        Continuation continuation = null;
        W w6 = C3498n.f45850a;
        if (h6 || K5 == w6) {
            K5 = new C2565v3(kVar, interfaceC3447i, continuation, 10);
            c3507s.g0(K5);
        }
        Function2 function2 = (Function2) K5;
        Object K9 = c3507s.K();
        if (K9 == w6) {
            K9 = j(obj);
            c3507s.g0(K9);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K9;
        boolean h10 = c3507s.h(function2);
        Object K10 = c3507s.K();
        if (h10 || K10 == w6) {
            K10 = new K0(function2, interfaceC3475b0, continuation, 1);
            c3507s.g0(K10);
        }
        C3474b.g(interfaceC3447i, kVar, (Function2) K10, c3507s);
        return interfaceC3475b0;
    }

    public static final InterfaceC3475b0 b(j0 j0Var, InterfaceC3500o interfaceC3500o, int i10) {
        return a(j0Var, j0Var.getValue(), l.f841a, interfaceC3500o, (i10 & 14) | ((i10 << 3) & 896), 0);
    }

    public static final j0.e c() {
        C2637g c2637g = J0.f45731b;
        j0.e eVar = (j0.e) c2637g.get();
        if (eVar != null) {
            return eVar;
        }
        j0.e eVar2 = new j0.e(new r[0]);
        c2637g.q(eVar2);
        return eVar2;
    }

    public static final F d(I0 i02, Function0 function0) {
        C2637g c2637g = J0.f45730a;
        return new F(i02, function0);
    }

    public static final F e(Function0 function0) {
        C2637g c2637g = J0.f45730a;
        return new F(null, function0);
    }

    public static final C0 f(float f6) {
        return new ParcelableSnapshotMutableFloatState(f6);
    }

    public static final E0 g(int i10) {
        return new ParcelableSnapshotMutableIntState(i10);
    }

    public static final E0 h(long j10) {
        return new ParcelableSnapshotMutableLongState(j10);
    }

    public static final InterfaceC3475b0 i(Object obj, I0 i02) {
        return new ParcelableSnapshotMutableState(obj, i02);
    }

    public static InterfaceC3475b0 j(Object obj) {
        return new ParcelableSnapshotMutableState(obj, W.f45776f);
    }

    public static final InterfaceC3475b0 k(InterfaceC3500o interfaceC3500o, Object obj, Function2 function2) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (K5 == w6) {
            K5 = j(obj);
            c3507s.g0(K5);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
        Unit unit = Unit.INSTANCE;
        boolean h6 = c3507s.h(function2);
        Object K9 = c3507s.K();
        if (h6 || K9 == w6) {
            K9 = new K0(function2, interfaceC3475b0, null, 0);
            c3507s.g0(K9);
        }
        C3474b.f(c3507s, unit, (Function2) K9);
        return interfaceC3475b0;
    }

    public static final InterfaceC3475b0 l(Object obj, InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        if (K5 == C3498n.f45850a) {
            K5 = j(obj);
            c3507s.g0(K5);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
        interfaceC3475b0.setValue(obj);
        return interfaceC3475b0;
    }

    public static final j m(Function0 function0) {
        return new j(new m1(function0, null));
    }
}
