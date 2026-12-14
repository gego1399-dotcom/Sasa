package e0;

import A.AbstractC0032a;
import I.AbstractC0471n;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import androidx.compose.material3.MinimumInteractiveModifier;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class w1 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43788c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A0.Q f43789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f43790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f43791f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G.j f43792g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f43793h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f43794i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f43795j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C4557b f43796k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(InterfaceC4837r interfaceC4837r, A0.Q q5, long j10, float f6, G.j jVar, boolean z5, Function0 function0, float f10, C4557b c4557b) {
        super(2);
        this.f43788c = interfaceC4837r;
        this.f43789d = q5;
        this.f43790e = j10;
        this.f43791f = f6;
        this.f43792g = jVar;
        this.f43793h = z5;
        this.f43794i = function0;
        this.f43795j = f10;
        this.f43796k = c4557b;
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
        h0.P0 p02 = AbstractC3108g0.f43597a;
        InterfaceC4837r d7 = this.f43788c.d(MinimumInteractiveModifier.f20844a);
        long c2 = x1.c(this.f43790e, this.f43791f, interfaceC3500o);
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        InterfaceC4837r c4 = androidx.compose.foundation.a.c(x1.b(d7, this.f43789d, c2, null, ((InterfaceC4633e) c3507s2.j(AbstractC0931u0.f15469h)).i0(this.f43795j)), this.f43792g, AbstractC3109g1.a(false, BitmapDescriptorFactory.HUE_RED, c3507s2, 0, 7), this.f43793h, null, this.f43794i, 24);
        Q0.M d8 = AbstractC0471n.d(C4822c.f54971a, true);
        int hashCode = Long.hashCode(c3507s2.f45926T);
        InterfaceC3489i0 l10 = c3507s2.l();
        InterfaceC4837r c10 = AbstractC4820a.c(c3507s2, c4);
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
        C3474b.q(c3507s2, c10, C0876k.f14847d);
        this.f43796k.invoke(c3507s2, 0);
        c3507s2.p(true);
        return Unit.INSTANCE;
    }
}
