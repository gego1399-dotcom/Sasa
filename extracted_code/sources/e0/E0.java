package e0;

import A.AbstractC0032a;
import B.C0128c;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0475s;
import I.C0476t;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import a1.AbstractC1115o;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import com.talabat.R;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class E0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f43185c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0128c f43186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f43187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t1 f43188f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f43189g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ dl.G f43190h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C4557b f43191i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(Function2 function2, C0128c c0128c, Function2 function22, t1 t1Var, Function0 function0, dl.G g8, C4557b c4557b) {
        super(2);
        this.f43185c = function2;
        this.f43186d = c0128c;
        this.f43187e = function22;
        this.f43188f = t1Var;
        this.f43189g = function0;
        this.f43190h = g8;
        this.f43191i = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z5;
        boolean z6;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        InterfaceC4837r a2 = AbstractC4820a.a(androidx.compose.foundation.layout.c.f20740a, T0.G0.f15252a, new I.r0(1, (I.p0) this.f43185c.invoke(interfaceC3500o, 0)));
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        C0128c c0128c = this.f43186d;
        boolean h6 = c3507s2.h(c0128c);
        Object K5 = c3507s2.K();
        h0.W w6 = C3498n.f45850a;
        if (h6 || K5 == w6) {
            K5 = new com.shakebugs.shake.internal.D(20, c0128c);
            c3507s2.g0(K5);
        }
        InterfaceC4837r a10 = androidx.compose.ui.graphics.a.a(a2, (Function1) K5);
        C0475s a11 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, 0);
        int hashCode = Long.hashCode(c3507s2.f45926T);
        InterfaceC3489i0 l10 = c3507s2.l();
        InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, a10);
        InterfaceC0877l.f14859d0.getClass();
        C0874j c0874j = C0876k.f14845b;
        c3507s2.Z();
        if (c3507s2.f45925S) {
            c3507s2.k(c0874j);
        } else {
            c3507s2.j0();
        }
        C0872i c0872i = C0876k.f14849f;
        C3474b.q(c3507s2, a11, c0872i);
        C0872i c0872i2 = C0876k.f14848e;
        C3474b.q(c3507s2, l10, c0872i2);
        C0872i c0872i3 = C0876k.f14850g;
        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
            AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i3);
        }
        C0872i c0872i4 = C0876k.f14847d;
        C3474b.q(c3507s2, c2, c0872i4);
        c3507s2.W(-1636564008);
        Function2 function2 = this.f43187e;
        if (function2 != null) {
            String A9 = im.c.A(c3507s2, R.string.m3c_bottom_sheet_collapse_description);
            String A10 = im.c.A(c3507s2, R.string.m3c_bottom_sheet_dismiss_description);
            String A11 = im.c.A(c3507s2, R.string.m3c_bottom_sheet_expand_description);
            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(C4822c.n);
            t1 t1Var = this.f43188f;
            boolean f6 = c3507s2.f(t1Var) | c3507s2.f(A10);
            Function0 function0 = this.f43189g;
            boolean f10 = f6 | c3507s2.f(function0) | c3507s2.f(A11);
            dl.G g8 = this.f43190h;
            boolean h10 = f10 | c3507s2.h(g8) | c3507s2.f(A9);
            Object K9 = c3507s2.K();
            if (h10 || K9 == w6) {
                I i10 = new I(t1Var, A10, A11, A9, function0, g8, 1);
                c3507s2.g0(i10);
                K9 = i10;
            }
            InterfaceC4837r a12 = AbstractC1115o.a(horizontalAlignElement, true, (Function1) K9);
            Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, false);
            int hashCode2 = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l11 = c3507s2.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s2, a12);
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C3474b.q(c3507s2, d7, c0872i);
            C3474b.q(c3507s2, l11, c0872i2);
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode2))) {
                AbstractC0032a.k(hashCode2, c3507s2, hashCode2, c0872i3);
            }
            C3474b.q(c3507s2, c4, c0872i4);
            function2.invoke(c3507s2, 0);
            z5 = true;
            c3507s2.p(true);
            z6 = false;
        } else {
            z5 = true;
            z6 = false;
        }
        c3507s2.p(z6);
        this.f43191i.invoke(C0476t.f6893a, c3507s2, 6);
        c3507s2.p(z5);
        return Unit.INSTANCE;
    }
}
