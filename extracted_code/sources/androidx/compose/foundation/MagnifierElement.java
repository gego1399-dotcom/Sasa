package androidx.compose.foundation;

import A.AbstractC0032a;
import A.B;
import D.d0;
import D.e0;
import D.p0;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import W7.t;
import a0.a0;
import a1.z;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import q1.i;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "LS0/d0;", "LD/d0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MagnifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final t f20682a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f20683b;

    /* renamed from: c, reason: collision with root package name */
    public final p0 f20684c;

    public MagnifierElement(t tVar, a0 a0Var, p0 p0Var) {
        this.f20682a = tVar;
        this.f20683b = a0Var;
        this.f20684c = p0Var;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new d0(this.f20682a, this.f20683b, this.f20684c);
    }

    public final int hashCode() {
        return this.f20684c.hashCode() + ((this.f20683b.hashCode() + B.h(AbstractC0032a.c(Float.NaN, AbstractC0032a.c(Float.NaN, B.f(B.h(AbstractC0032a.c(Float.NaN, this.f20682a.hashCode() * 961, 31), 31, true), 31, 9205357640488583168L), 31), 31), 31, true)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        d0 d0Var = (d0) abstractC4836q;
        d0Var.getClass();
        p0 p0Var = d0Var.f2890q;
        View view = d0Var.f2891r;
        InterfaceC4633e interfaceC4633e = d0Var.f2892s;
        d0Var.f2888o = this.f20682a;
        d0Var.f2889p = this.f20683b;
        p0 p0Var2 = this.f20684c;
        d0Var.f2890q = p0Var2;
        View q5 = AbstractC0882q.q(d0Var);
        InterfaceC4633e interfaceC4633e2 = AbstractC0880o.g(d0Var).f20970x;
        if (d0Var.f2893t != null) {
            z zVar = e0.f2903a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(Float.NaN)) && !p0Var2.b()) || !i.a(Float.NaN, Float.NaN) || !i.a(Float.NaN, Float.NaN) || !Intrinsics.areEqual(p0Var2, p0Var) || !Intrinsics.areEqual(q5, view) || !Intrinsics.areEqual(interfaceC4633e2, interfaceC4633e)) {
                d0Var.L0();
            }
        }
        d0Var.M0();
    }
}
