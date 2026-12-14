package T0;

import A.AbstractC0032a;
import A.C0038g;
import B.C0143j0;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0475s;
import I.C0476t;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.C0983m;
import androidx.compose.ui.platform.AndroidComposeView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.AbstractC3120k0;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q0.InterfaceC4620c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class P extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15298c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15300e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f15301f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(Object obj, Object obj2, Object obj3, int i10) {
        super(2);
        this.f15298c = i10;
        this.f15301f = obj;
        this.f15299d = obj2;
        this.f15300e = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f15298c;
        Object obj3 = this.f15300e;
        Object obj4 = this.f15299d;
        Object obj5 = this.f15301f;
        switch (i10) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC0931u0.a((AndroidComposeView) obj5, (C0892a0) obj4, (Function2) obj3, c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC0931u0.a((S0.u0) obj5, (C0892a0) obj4, (Function2) obj3, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 2:
                ((Number) obj2).intValue();
                Mj.a.d((C0983m) obj5, (InterfaceC4620c) obj4, (C4557b) obj3, (InterfaceC3500o) obj, C3474b.t(385));
                break;
            case 3:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                dl.J.x((dl.G) obj5, null, null, new B.G0(floatValue, (C0143j0) obj4, (C0983m) obj3, (Continuation) null), 3);
                break;
            case 4:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.z()) {
                        c3507s2.Q();
                        break;
                    }
                }
                InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g((InterfaceC4837r) obj5, BitmapDescriptorFactory.HUE_RED, AbstractC3120k0.f43663d, 1);
                I.V v10 = I.V.f6771a;
                InterfaceC4837r Y10 = Mj.a.Y(androidx.compose.foundation.layout.b.j(g8), (D.x0) obj4);
                C4557b c4557b = (C4557b) obj3;
                C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, interfaceC3500o2, 0);
                int l10 = C3474b.l(interfaceC3500o2);
                C3507s c3507s3 = (C3507s) interfaceC3500o2;
                InterfaceC3489i0 l11 = c3507s3.l();
                InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o2, Y10);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s3.Z();
                if (c3507s3.f45925S) {
                    c3507s3.k(c0874j);
                } else {
                    c3507s3.j0();
                }
                C3474b.q(interfaceC3500o2, a2, C0876k.f14849f);
                C3474b.q(interfaceC3500o2, l11, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(l10))) {
                    AbstractC0032a.k(l10, c3507s3, l10, c0872i);
                }
                C3474b.q(interfaceC3500o2, c2, C0876k.f14847d);
                c4557b.invoke(C0476t.f6893a, interfaceC3500o2, 6);
                c3507s3.p(true);
                break;
            case 5:
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s4 = (C3507s) interfaceC3500o3;
                    if (c3507s4.z()) {
                        c3507s4.Q();
                        break;
                    }
                }
                InterfaceC4837r c4 = androidx.compose.ui.layout.a.c(C4834o.f54997a, "Container");
                float f6 = e0.T0.f43457a;
                InterfaceC4837r c10 = androidx.compose.ui.draw.a.c(c4, new C0038g(25, new f0.C((InterfaceC3475b0) obj5, InterfaceC3475b0.class, AppMeasurementSdk.ConditionalUserProperty.VALUE, "getValue()Ljava/lang/Object;", 0), (I.b0) obj4));
                C4557b c4557b2 = (C4557b) obj3;
                Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, true);
                int l12 = C3474b.l(interfaceC3500o3);
                C3507s c3507s5 = (C3507s) interfaceC3500o3;
                InterfaceC3489i0 l13 = c3507s5.l();
                InterfaceC4837r c11 = AbstractC4820a.c(interfaceC3500o3, c10);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j2 = C0876k.f14845b;
                c3507s5.Z();
                if (c3507s5.f45925S) {
                    c3507s5.k(c0874j2);
                } else {
                    c3507s5.j0();
                }
                C3474b.q(interfaceC3500o3, d7, C0876k.f14849f);
                C3474b.q(interfaceC3500o3, l13, C0876k.f14848e);
                C0872i c0872i2 = C0876k.f14850g;
                if (c3507s5.f45925S || !Intrinsics.areEqual(c3507s5.K(), Integer.valueOf(l12))) {
                    AbstractC0032a.k(l12, c3507s5, l12, c0872i2);
                }
                C3474b.q(interfaceC3500o3, c11, C0876k.f14847d);
                c4557b2.invoke(interfaceC3500o3, 0);
                c3507s5.p(true);
                break;
            default:
                ((Number) obj2).intValue();
                pj.c.a((Function0) obj5, (u1.o) obj4, (C4557b) obj3, (InterfaceC3500o) obj, C3474b.t(385));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(Object obj, Object obj2, Function2 function2, int i10, int i11) {
        super(2);
        this.f15298c = i11;
        this.f15301f = obj;
        this.f15299d = obj2;
        this.f15300e = function2;
    }
}
