package P;

import F.EnumC0338i0;
import T0.C0919o;
import T0.G0;
import a0.C1067V;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3500o;
import i1.C3641D;
import i1.InterfaceC3644G;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import q1.AbstractC4629a;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class G implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f11637a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1.M f11638b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11639c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f11641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1.w f11642f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3644G f11643g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11644h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11645i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11646j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11647k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M.b f11648l;
    public final /* synthetic */ C1067V m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Function1 f11649o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i1.q f11650p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f11651q;

    public G(Z z5, d1.M m, int i10, int i11, w0 w0Var, i1.w wVar, InterfaceC3644G interfaceC3644G, InterfaceC4837r interfaceC4837r, InterfaceC4837r interfaceC4837r2, InterfaceC4837r interfaceC4837r3, InterfaceC4837r interfaceC4837r4, M.b bVar, C1067V c1067v, boolean z6, Function1 function1, i1.q qVar, InterfaceC4633e interfaceC4633e) {
        this.f11637a = z5;
        this.f11638b = m;
        this.f11639c = i10;
        this.f11640d = i11;
        this.f11641e = w0Var;
        this.f11642f = wVar;
        this.f11643g = interfaceC3644G;
        this.f11644h = interfaceC4837r;
        this.f11645i = interfaceC4837r2;
        this.f11646j = interfaceC4837r3;
        this.f11647k = interfaceC4837r4;
        this.f11648l = bVar;
        this.m = c1067v;
        this.n = z6;
        this.f11649o = function1;
        this.f11650p = qVar;
        this.f11651q = interfaceC4633e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC4837r f02;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            Z z5 = this.f11637a;
            InterfaceC4837r d7 = androidx.compose.foundation.layout.c.d(C4834o.f54997a, ((q1.i) ((H0) z5.f11756g).getValue()).f54249a, BitmapDescriptorFactory.HUE_RED, 2);
            C0919o c0919o = G0.f15252a;
            int i10 = this.f11639c;
            int i11 = this.f11640d;
            d1.M m = this.f11638b;
            InterfaceC4837r a2 = AbstractC4820a.a(d7, c0919o, new P(i10, i11, m));
            i1.w wVar = this.f11642f;
            long j10 = wVar.f46638b;
            boolean h6 = c3507s.h(z5);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new B.I(24, z5);
                c3507s.g0(K5);
            }
            Function0 function0 = (Function0) K5;
            w0 w0Var = this.f11641e;
            EnumC0338i0 enumC0338i0 = (EnumC0338i0) ((H0) w0Var.f11982f).getValue();
            int i12 = d1.L.f41646c;
            int i13 = (int) (j10 >> 32);
            long j11 = w0Var.f11981e;
            if (i13 == ((int) (j11 >> 32)) && (i13 = (int) (j10 & 4294967295L)) == ((int) (j11 & 4294967295L))) {
                i13 = d1.L.f(j10);
            }
            w0Var.f11981e = j10;
            C3641D a10 = E0.a(this.f11643g, wVar.f46637a);
            int ordinal = enumC0338i0.ordinal();
            if (ordinal == 0) {
                f02 = new F0(w0Var, i13, a10, function0);
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                f02 = new Q(w0Var, i13, a10, function0);
            }
            Rj.J.d(androidx.compose.foundation.relocation.a.a(AbstractC4820a.a(AbstractC4629a.c(a2).d(f02).d(this.f11644h).d(this.f11645i), c0919o, new I.r0(2, m)).d(this.f11646j).d(this.f11647k), this.f11648l), p0.h.d(1412697320, new F(this.m, z5, this.n, this.f11649o, wVar, this.f11650p, this.f11651q, this.f11640d), c3507s), c3507s, 48);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
