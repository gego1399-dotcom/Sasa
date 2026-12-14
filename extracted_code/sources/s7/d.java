package S7;

import T0.AbstractC0931u0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.h;
import q1.t;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f15040a;

    /* renamed from: b, reason: collision with root package name */
    public final t f15041b;

    /* renamed from: c, reason: collision with root package name */
    public final a f15042c;

    public d(e inputController, t layoutDirection, a aVar) {
        Intrinsics.d(inputController, "inputController");
        Intrinsics.d(layoutDirection, "layoutDirection");
        this.f15040a = inputController;
        this.f15041b = layoutDirection;
        this.f15042c = aVar;
    }

    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1777151952);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Unit unit = Unit.INSTANCE;
            boolean h6 = c3507s.h(this);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new f(this, null, 0);
                c3507s.g0(K5);
            }
            C3474b.f(c3507s, unit, (Function2) K5);
            C3474b.a(AbstractC0931u0.n.a(this.f15041b), h.d(-1708874896, new c(this), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new c(this, i10);
        }
    }
}
