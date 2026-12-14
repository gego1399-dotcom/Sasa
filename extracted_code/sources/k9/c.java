package k9;

import A.AbstractC0032a;
import A.M;
import I.AbstractC0467j;
import I.C0475s;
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
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f50565b;

    public /* synthetic */ c(int i10, Function2 function2) {
        this.f50564a = i10;
        this.f50565b = function2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f50564a) {
            case 0:
                String unused$var$ = (String) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(unused$var$, "$unused$var$");
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    this.f50565b.invoke(c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                M AnimatedVisibility = (M) obj;
                ((Integer) obj3).intValue();
                Intrinsics.d(AnimatedVisibility, "$this$AnimatedVisibility");
                this.f50565b.invoke((InterfaceC3500o) obj2, 0);
                break;
            case 2:
                M AnimatedVisibility2 = (M) obj;
                ((Integer) obj3).intValue();
                Intrinsics.d(AnimatedVisibility2, "$this$AnimatedVisibility");
                this.f50565b.invoke((InterfaceC3500o) obj2, 0);
                break;
            case 3:
                M AnimatedVisibility3 = (M) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                ((Integer) obj3).getClass();
                Intrinsics.d(AnimatedVisibility3, "$this$AnimatedVisibility");
                InterfaceC4837r i10 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 16, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, interfaceC3500o2, 0);
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                int hashCode = Long.hashCode(c3507s2.f45926T);
                InterfaceC3489i0 l10 = c3507s2.l();
                InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o2, i10);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s2.Z();
                if (c3507s2.f45925S) {
                    c3507s2.k(c0874j);
                } else {
                    c3507s2.j0();
                }
                C3474b.q(interfaceC3500o2, a2, C0876k.f14849f);
                C3474b.q(interfaceC3500o2, l10, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                    AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                }
                C3474b.q(interfaceC3500o2, c2, C0876k.f14847d);
                Function2 function2 = this.f50565b;
                if (function2 == null) {
                    c3507s2.W(1720317315);
                } else {
                    c3507s2.W(-914337218);
                    function2.invoke(interfaceC3500o2, 0);
                }
                c3507s2.p(false);
                c3507s2.p(true);
                break;
            default:
                M AnimatedVisibility4 = (M) obj;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                ((Integer) obj3).getClass();
                Intrinsics.d(AnimatedVisibility4, "$this$AnimatedVisibility");
                InterfaceC4837r i11 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 16, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                C0475s a10 = I.r.a(AbstractC0467j.f6827c, C4822c.m, interfaceC3500o3, 0);
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                int hashCode2 = Long.hashCode(c3507s3.f45926T);
                InterfaceC3489i0 l11 = c3507s3.l();
                InterfaceC4837r c4 = AbstractC4820a.c(interfaceC3500o3, i11);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j2 = C0876k.f14845b;
                c3507s3.Z();
                if (c3507s3.f45925S) {
                    c3507s3.k(c0874j2);
                } else {
                    c3507s3.j0();
                }
                C3474b.q(interfaceC3500o3, a10, C0876k.f14849f);
                C3474b.q(interfaceC3500o3, l11, C0876k.f14848e);
                C0872i c0872i2 = C0876k.f14850g;
                if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(hashCode2))) {
                    AbstractC0032a.k(hashCode2, c3507s3, hashCode2, c0872i2);
                }
                C3474b.q(interfaceC3500o3, c4, C0876k.f14847d);
                Function2 function22 = this.f50565b;
                if (function22 == null) {
                    c3507s3.W(402418170);
                } else {
                    c3507s3.W(-264113433);
                    function22.invoke(interfaceC3500o3, 0);
                }
                c3507s3.p(false);
                c3507s3.p(true);
                break;
        }
        return Unit.INSTANCE;
    }
}
