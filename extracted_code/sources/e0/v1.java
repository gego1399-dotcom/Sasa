package e0;

import A.AbstractC0032a;
import D.C0248v;
import I.AbstractC0471n;
import M0.C0596o;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import a1.AbstractC1115o;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class v1 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43774c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A0.Q f43775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f43776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f43777f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0248v f43778g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f43779h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C4557b f43780i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(InterfaceC4837r interfaceC4837r, A0.Q q5, long j10, float f6, C0248v c0248v, float f10, C4557b c4557b) {
        super(2);
        this.f43774c = interfaceC4837r;
        this.f43775d = q5;
        this.f43776e = j10;
        this.f43777f = f6;
        this.f43778g = c0248v;
        this.f43779h = f10;
        this.f43780i = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        long c2 = x1.c(this.f43776e, this.f43777f, interfaceC3500o);
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        InterfaceC4837r a2 = AbstractC1115o.a(x1.b(this.f43774c, this.f43775d, c2, this.f43778g, ((InterfaceC4633e) c3507s2.j(AbstractC0931u0.f15469h)).i0(this.f43779h)), false, C3107g.f43595l);
        Unit unit = Unit.INSTANCE;
        Rg.f fVar = new Rg.f(2, null, 4);
        C0596o c0596o = M0.J.f9948a;
        InterfaceC4837r d7 = a2.d(new SuspendPointerInputElement(unit, null, new M0.I(fVar), 6));
        Q0.M d8 = AbstractC0471n.d(C4822c.f54971a, true);
        int hashCode = Long.hashCode(c3507s2.f45926T);
        InterfaceC3489i0 l10 = c3507s2.l();
        InterfaceC4837r c4 = AbstractC4820a.c(c3507s2, d7);
        InterfaceC0877l.f14859d0.getClass();
        C0874j c0874j = C0876k.f14845b;
        c3507s2.Z();
        if (c3507s2.f45925S) {
            c3507s2.k(c0874j);
        } else {
            c3507s2.j0();
        }
        C3474b.q(c3507s2, d8, C0876k.f14849f);
        C3474b.q(c3507s2, l10, C0876k.f14848e);
        C0872i c0872i = C0876k.f14850g;
        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
            AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
        }
        C3474b.q(c3507s2, c4, C0876k.f14847d);
        this.f43780i.invoke(c3507s2, 0);
        c3507s2.p(true);
        return Unit.INSTANCE;
    }
}
