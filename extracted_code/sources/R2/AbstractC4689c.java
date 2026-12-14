package r2;

import B.C0124a;
import D9.h;
import I.E;
import androidx.lifecycle.InterfaceC1349x;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;

/* renamed from: r2.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4689c {
    public static final void a(Boolean bool, Object obj, InterfaceC1349x interfaceC1349x, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(696924721);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(bool) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | (c3507s.h(obj) ? 32 : 16) | 128 | (c3507s.h(function1) ? 2048 : 1024);
        if (c3507s.N(i12 & 1, (i12 & 1171) != 1170)) {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                interfaceC1349x = (InterfaceC1349x) c3507s.j(AbstractC4691e.f54517a);
            } else {
                c3507s.Q();
            }
            int i13 = i12 & (-897);
            c3507s.q();
            boolean f6 = c3507s.f(bool) | c3507s.f(obj) | c3507s.f(interfaceC1349x);
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                K5 = new C4690d(interfaceC1349x.getLifecycle());
                c3507s.g0(K5);
            }
            b(interfaceC1349x, (C4690d) K5, function1, c3507s, (i13 >> 3) & 896);
        } else {
            c3507s.Q();
        }
        InterfaceC1349x interfaceC1349x2 = interfaceC1349x;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(bool, obj, interfaceC1349x2, function1, i10, 8);
        }
    }

    public static final void b(InterfaceC1349x interfaceC1349x, C4690d c4690d, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(228371534);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(interfaceC1349x) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4690d) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(function1) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            boolean h6 = c3507s.h(c4690d) | ((i11 & 896) == 256) | c3507s.h(interfaceC1349x);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new C0124a(interfaceC1349x, c4690d, function1, 23);
                c3507s.g0(K5);
            }
            C3474b.c(interfaceC1349x, c4690d, (Function1) K5, c3507s);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(interfaceC1349x, c4690d, function1, i10, 16);
        }
    }
}
