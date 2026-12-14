package androidx.compose.material.ripple;

import A0.AbstractC0060d;
import A0.InterfaceC0074s;
import A0.InterfaceC0077v;
import D0.a;
import G.j;
import G.k;
import G.l;
import G.m;
import G.n;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.B;
import S0.InterfaceC0878m;
import S0.InterfaceC0883s;
import S0.M;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.deliveryhero.perseus.e;
import com.shakebugs.shake.internal.V;
import d0.AbstractC2821f;
import d0.AbstractC2827l;
import d0.C2817b;
import d0.C2820e;
import d0.C2822g;
import d0.C2824i;
import dl.J;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import q1.s;
import t0.AbstractC4836q;
import y.C5248F;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material/ripple/RippleNode;", "Lt0/q;", "LS0/m;", "LS0/s;", "LS0/B;", "LA0/v;", "color", "LA0/v;", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class RippleNode extends AbstractC4836q implements InterfaceC0878m, InterfaceC0883s, B {
    private final InterfaceC0077v color;

    /* renamed from: o, reason: collision with root package name */
    public final j f20832o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f20833p;

    /* renamed from: q, reason: collision with root package name */
    public final float f20834q;

    /* renamed from: r, reason: collision with root package name */
    public final Function0 f20835r;

    /* renamed from: s, reason: collision with root package name */
    public a f20836s;

    /* renamed from: t, reason: collision with root package name */
    public float f20837t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f20838v;
    public long u = 0;

    /* renamed from: w, reason: collision with root package name */
    public final C5248F f20839w = new C5248F();

    public RippleNode(j jVar, boolean z5, float f6, InterfaceC0077v interfaceC0077v, Function0 function0) {
        this.f20832o = jVar;
        this.f20833p = z5;
        this.f20834q = f6;
        this.color = interfaceC0077v;
        this.f20835r = function0;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        J.x(y0(), null, null, new V(this, (Continuation) null, 2), 3);
    }

    @Override // S0.InterfaceC0883s
    public final void I(M m) {
        m.a();
        a aVar = this.f20836s;
        if (aVar != null) {
            aVar.h(m, this.f20837t, this.color.a());
        }
        C2817b c2817b = (C2817b) this;
        InterfaceC0074s v10 = m.f14674a.f2201b.v();
        C2824i c2824i = c2817b.f41550y;
        if (c2824i != null) {
            c2824i.e(c2817b.u, Mj.a.R(c2817b.f20837t), c2817b.color.a(), ((C2820e) c2817b.f20835r.invoke()).f41558d);
            c2824i.draw(AbstractC0060d.a(v10));
        }
    }

    public final void K0(n nVar) {
        C2824i c2824i;
        if (!(nVar instanceof l)) {
            if (nVar instanceof m) {
                C2824i c2824i2 = ((C2817b) this).f41550y;
                if (c2824i2 != null) {
                    c2824i2.d();
                    return;
                }
                return;
            }
            if (!(nVar instanceof k) || (c2824i = ((C2817b) this).f41550y) == null) {
                return;
            }
            c2824i.d();
            return;
        }
        l lVar = (l) nVar;
        long j10 = this.u;
        float f6 = this.f20837t;
        C2817b c2817b = (C2817b) this;
        C2822g c2822g = c2817b.f41549x;
        if (c2822g != null) {
            Intrinsics.checkNotNull(c2822g);
        } else {
            c2822g = AbstractC2827l.a(AbstractC2827l.b((View) AbstractC0882q.e(c2817b, AndroidCompositionLocals_androidKt.f21103f)));
            c2817b.f41549x = c2822g;
            Intrinsics.checkNotNull(c2822g);
        }
        C2824i a2 = c2822g.a(c2817b);
        a2.b(lVar, c2817b.f20833p, j10, Mj.a.R(f6), c2817b.color.a(), ((C2820e) c2817b.f20835r.invoke()).f41558d, new e(2, c2817b));
        c2817b.f41550y = a2;
        AbstractC0882q.i(c2817b);
    }

    @Override // S0.B
    public final void i(long j10) {
        this.f20838v = true;
        InterfaceC4633e interfaceC4633e = AbstractC0880o.g(this).f20970x;
        this.u = s.k(j10);
        float f6 = this.f20834q;
        this.f20837t = Float.isNaN(f6) ? AbstractC2821f.a(interfaceC4633e, this.f20833p, this.u) : interfaceC4633e.i0(f6);
        C5248F c5248f = this.f20839w;
        Object[] objArr = c5248f.f57893a;
        int i10 = c5248f.f57894b;
        for (int i11 = 0; i11 < i10; i11++) {
            K0((n) objArr[i11]);
        }
        c5248f.i();
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
