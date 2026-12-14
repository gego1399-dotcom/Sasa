package e0;

import A.AbstractC0032a;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0475s;
import I.C0476t;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: e0.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3129o extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43710c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4557b f43711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3129o(C4557b c4557b, int i10) {
        super(2);
        this.f43710c = i10;
        this.f43711d = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43710c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        break;
                    }
                }
                I.i0 a2 = I.g0.a(AbstractC0467j.f6826b, C4822c.f54981k, interfaceC3500o, 54);
                int l10 = C3474b.l(interfaceC3500o);
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                InterfaceC3489i0 l11 = c3507s2.l();
                InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o, C4834o.f54997a);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s2.Z();
                if (c3507s2.f45925S) {
                    c3507s2.k(c0874j);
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
                this.f43711d.invoke(I.k0.f6833a, interfaceC3500o, 6);
                c3507s2.p(true);
                break;
            case 1:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s3 = (C3507s) interfaceC3500o2;
                    if (c3507s3.z()) {
                        c3507s3.Q();
                        break;
                    }
                }
                C0475s a10 = I.r.a(AbstractC0467j.f6827c, C4822c.m, interfaceC3500o2, 0);
                int l12 = C3474b.l(interfaceC3500o2);
                C3507s c3507s4 = (C3507s) interfaceC3500o2;
                InterfaceC3489i0 l13 = c3507s4.l();
                InterfaceC4837r c4 = AbstractC4820a.c(interfaceC3500o2, C4834o.f54997a);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j2 = C0876k.f14845b;
                c3507s4.Z();
                if (c3507s4.f45925S) {
                    c3507s4.k(c0874j2);
                } else {
                    c3507s4.j0();
                }
                C3474b.q(interfaceC3500o2, a10, C0876k.f14849f);
                C3474b.q(interfaceC3500o2, l13, C0876k.f14848e);
                C0872i c0872i2 = C0876k.f14850g;
                if (c3507s4.f45925S || !Intrinsics.areEqual(c3507s4.K(), Integer.valueOf(l12))) {
                    AbstractC0032a.k(l12, c3507s4, l12, c0872i2);
                }
                C3474b.q(interfaceC3500o2, c4, C0876k.f14847d);
                this.f43711d.invoke(C0476t.f6893a, interfaceC3500o2, 6);
                c3507s4.p(true);
                break;
            default:
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s5 = (C3507s) interfaceC3500o3;
                    if (c3507s5.z()) {
                        c3507s5.Q();
                        break;
                    }
                }
                InterfaceC4837r i10 = androidx.compose.foundation.layout.b.i(I.j0.a(C4834o.f54997a, 1.0f), 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, 10);
                Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, false);
                int l14 = C3474b.l(interfaceC3500o3);
                C3507s c3507s6 = (C3507s) interfaceC3500o3;
                InterfaceC3489i0 l15 = c3507s6.l();
                InterfaceC4837r c10 = AbstractC4820a.c(interfaceC3500o3, i10);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j3 = C0876k.f14845b;
                c3507s6.Z();
                if (c3507s6.f45925S) {
                    c3507s6.k(c0874j3);
                } else {
                    c3507s6.j0();
                }
                C3474b.q(interfaceC3500o3, d7, C0876k.f14849f);
                C3474b.q(interfaceC3500o3, l15, C0876k.f14848e);
                C0872i c0872i3 = C0876k.f14850g;
                if (c3507s6.f45925S || !Intrinsics.areEqual(c3507s6.K(), Integer.valueOf(l14))) {
                    AbstractC0032a.k(l14, c3507s6, l14, c0872i3);
                }
                C3474b.q(interfaceC3500o3, c10, C0876k.f14847d);
                this.f43711d.invoke(interfaceC3500o3, 0);
                c3507s6.p(true);
                break;
        }
        return Unit.INSTANCE;
    }
}
