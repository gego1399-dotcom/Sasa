package P;

import A.AbstractC0032a;
import I.AbstractC0471n;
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
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* renamed from: P.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0653b implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f11779a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11780b;

    public C0653b(long j10, InterfaceC4837r interfaceC4837r) {
        this.f11779a = j10;
        this.f11780b = interfaceC4837r;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            long j10 = this.f11779a;
            if (j10 != 9205357640488583168L) {
                c3507s.W(-1244013944);
                InterfaceC4837r f6 = androidx.compose.foundation.layout.c.f(this.f11780b, q1.l.b(j10), q1.l.a(j10), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 12);
                Q0.M d7 = AbstractC0471n.d(C4822c.f54972b, false);
                int hashCode = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l10 = c3507s.l();
                InterfaceC4837r c2 = AbstractC4820a.c(c3507s, f6);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d7, C0876k.f14849f);
                C3474b.q(c3507s, l10, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                    AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                }
                C3474b.q(c3507s, c2, C0876k.f14847d);
                AbstractC0659e.b(null, c3507s, 0, 1);
                c3507s.p(true);
                c3507s.p(false);
            } else {
                c3507s.W(-1243644858);
                AbstractC0659e.b(this.f11780b, c3507s, 0, 0);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
