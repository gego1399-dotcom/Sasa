package e0;

import A.AbstractC0032a;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.C0919o;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q1.AbstractC4629a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: e0.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3125m extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.p0 f43677c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f43678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F1 f43679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4557b f43680f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d1.M f43681g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f43682h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f43683i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C4557b f43684j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C4557b f43685k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f43686l;
    public final /* synthetic */ Km.f m;
    public final /* synthetic */ C4557b n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d1.M f43687o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f43688p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.u f43689q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f43690r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3125m(I.p0 p0Var, float f6, F1 f12, C4557b c4557b, d1.M m, float f10, boolean z5, C4557b c4557b2, C4557b c4557b3, float f11, Km.f fVar, C4557b c4557b4, d1.M m6, float f13, kotlin.jvm.internal.u uVar, boolean z6) {
        super(2);
        this.f43677c = p0Var;
        this.f43678d = f6;
        this.f43679e = f12;
        this.f43680f = c4557b;
        this.f43681g = m;
        this.f43682h = f10;
        this.f43683i = z5;
        this.f43684j = c4557b2;
        this.f43685k = c4557b3;
        this.f43686l = f11;
        this.m = fVar;
        this.n = c4557b4;
        this.f43687o = m6;
        this.f43688p = f13;
        this.f43689q = uVar;
        this.f43690r = z6;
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
        C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, interfaceC3500o, 0);
        int l10 = C3474b.l(interfaceC3500o);
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        InterfaceC3489i0 l11 = c3507s2.l();
        C4834o c4834o = C4834o.f54997a;
        InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o, c4834o);
        InterfaceC0877l.f14859d0.getClass();
        Function0 function0 = C0876k.f14845b;
        c3507s2.Z();
        if (c3507s2.f45925S) {
            c3507s2.k(function0);
        } else {
            c3507s2.j0();
        }
        C3474b.q(interfaceC3500o, a2, C0876k.f14849f);
        C3474b.q(interfaceC3500o, l11, C0876k.f14848e);
        C0872i c0872i = C0876k.f14850g;
        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(l10))) {
            AbstractC0032a.k(l10, c3507s2, l10, c0872i);
        }
        C3474b.q(interfaceC3500o, c2, C0876k.f14847d);
        C0919o c0919o = T0.G0.f15252a;
        I.p0 p0Var = this.f43677c;
        InterfaceC4837r c4 = AbstractC4629a.c(AbstractC4820a.a(c4834o, c0919o, new I.r0(1, p0Var)));
        float f6 = this.f43678d;
        InterfaceC4837r d7 = androidx.compose.foundation.layout.c.d(c4, BitmapDescriptorFactory.HUE_RED, f6, 1);
        C3119k c3119k = new C3119k();
        F1 f12 = this.f43679e;
        r.c(d7, c3119k, f12.f43219c, f12.f43220d, f12.f43221e, this.f43680f, this.f43681g, this.f43682h, AbstractC0467j.f6829e, 0, this.f43683i, this.f43684j, this.f43685k, interfaceC3500o, 905969712, 3078);
        InterfaceC4837r d8 = androidx.compose.foundation.layout.c.d(AbstractC4629a.c(AbstractC4820a.a(c4834o, c0919o, new I.r0(1, new I.Z(p0Var, AbstractC0461d.f6805h)))), BitmapDescriptorFactory.HUE_RED, this.f43686l - f6, 1);
        final Km.f fVar = this.m;
        boolean f10 = c3507s2.f(fVar);
        Object K5 = c3507s2.K();
        if (f10 || K5 == C3498n.f45850a) {
            K5 = new m1() { // from class: e0.l
                @Override // e0.m1
                public final float a() {
                    J1 G5;
                    Km.f fVar2 = Km.f.this;
                    return (fVar2 == null || (G5 = fVar2.G()) == null) ? BitmapDescriptorFactory.HUE_RED : G5.b();
                }
            };
            c3507s2.g0(K5);
        }
        r.c(d8, (m1) K5, f12.f43219c, f12.f43220d, f12.f43221e, this.n, this.f43687o, this.f43688p, AbstractC0467j.f6828d, this.f43689q.f50900a, this.f43690r, S.f43453a, S.f43454b, interfaceC3500o, 905969664, 3456);
        c3507s2.p(true);
        return Unit.INSTANCE;
    }
}
