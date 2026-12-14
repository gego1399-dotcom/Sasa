package h9;

import A.AbstractC0032a;
import A0.C0070n;
import B.C0124a;
import B5.b0;
import I.AbstractC0467j;
import I.C0462e;
import I.g0;
import I.i0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import am.C1213b;
import am.h;
import am.y;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.AbstractC2870b;
import d9.C2876h;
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
import o1.C4475l;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4827h;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: h9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3558b implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46172a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f46173b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f46174c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c9.c f46175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2876h f46176e;

    public /* synthetic */ C3558b(InterfaceC4837r interfaceC4837r, c9.c cVar, C2876h c2876h, Function0 function0) {
        this.f46173b = interfaceC4837r;
        this.f46175d = cVar;
        this.f46176e = c2876h;
        this.f46174c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46172a) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    C4827h c4827h = C4822c.m;
                    C0462e c0462e = AbstractC0467j.f6827c;
                    c9.c cVar = this.f46175d;
                    boolean f6 = c3507s.f(cVar);
                    C2876h c2876h = this.f46176e;
                    boolean h6 = f6 | c3507s.h(c2876h);
                    Function0 function0 = this.f46174c;
                    boolean f10 = h6 | c3507s.f(function0);
                    Object K5 = c3507s.K();
                    if (f10 || K5 == C3498n.f45850a) {
                        K5 = new C0124a(cVar, c2876h, function0, 18);
                        c3507s.g0(K5);
                    }
                    Qb.a.a(this.f46173b, null, null, c0462e, c4827h, null, false, null, (Function1) K5, c3507s, 221184, 462);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Function0 function02 = this.f46174c;
                    boolean f11 = c3507s2.f(function02);
                    Object K9 = c3507s2.K();
                    if (f11 || K9 == C3498n.f45850a) {
                        K9 = new b0(9, function02);
                        c3507s2.g0(K9);
                    }
                    InterfaceC4837r d7 = androidx.compose.foundation.a.d(this.f46173b, null, (Function0) K9, 7);
                    i0 a2 = g0.a(AbstractC0467j.g(4), C4822c.f54981k, c3507s2, 54);
                    int hashCode = Long.hashCode(c3507s2.f45926T);
                    InterfaceC3489i0 l10 = c3507s2.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, d7);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s2.Z();
                    if (c3507s2.f45925S) {
                        c3507s2.k(c0874j);
                    } else {
                        c3507s2.j0();
                    }
                    C3474b.q(c3507s2, a2, C0876k.f14849f);
                    C3474b.q(c3507s2, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                    }
                    C3474b.q(c3507s2, c2, C0876k.f14847d);
                    InterfaceC4837r g8 = androidx.compose.foundation.layout.c.g(C4834o.f54997a, 16);
                    F0.a a10 = h.a((C1213b) W8.b.f17761c.getValue(), c3507s2, 0);
                    c9.c cVar2 = this.f46175d;
                    K0.c.c(a10, null, g8, null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(AbstractC2870b.h(cVar2), 5), c3507s2, 432, 56);
                    com.bumptech.glide.d.d(null, AbstractC2870b.h(cVar2), cVar2.f23614b.f23647c, this.f46176e.a((y) W8.d.f17795x.getValue(), c3507s2, 0), 6, C4475l.f53340c, c3507s2, 196608, 1);
                    c3507s2.p(true);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C3558b(InterfaceC4837r interfaceC4837r, Function0 function0, c9.c cVar, C2876h c2876h) {
        this.f46173b = interfaceC4837r;
        this.f46174c = function0;
        this.f46175d = cVar;
        this.f46176e = c2876h;
    }
}
