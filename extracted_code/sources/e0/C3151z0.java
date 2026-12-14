package e0;

import A.AbstractC0032a;
import B.C0128c;
import I.AbstractC0471n;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import a1.AbstractC1115o;
import h0.C3474b;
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

/* renamed from: e0.z0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3151z0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f43854c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f43855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f43856e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0128c f43857f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dl.G f43858g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f43859h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43860i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f43861j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0.Q f43862k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f43863l;
    public final /* synthetic */ long m;
    public final /* synthetic */ float n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Function2 f43864o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Function2 f43865p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4557b f43866q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3151z0(long j10, Function0 function0, t1 t1Var, C0128c c0128c, dl.G g8, Function1 function1, InterfaceC4837r interfaceC4837r, float f6, A0.Q q5, long j11, long j12, float f10, Function2 function2, Function2 function22, C4557b c4557b) {
        super(2);
        this.f43854c = j10;
        this.f43855d = function0;
        this.f43856e = t1Var;
        this.f43857f = c0128c;
        this.f43858g = g8;
        this.f43859h = function1;
        this.f43860i = interfaceC4837r;
        this.f43861j = f6;
        this.f43862k = q5;
        this.f43863l = j11;
        this.m = j12;
        this.n = f10;
        this.f43864o = function2;
        this.f43865p = function22;
        this.f43866q = c4557b;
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
        InterfaceC4837r a2 = AbstractC1115o.a(AbstractC4820a.a(androidx.compose.foundation.layout.c.f20741b, T0.G0.f15252a, new I.s0(0)), false, C3107g.f43589f);
        Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, false);
        int l10 = C3474b.l(interfaceC3500o);
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        InterfaceC3489i0 l11 = c3507s2.l();
        InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o, a2);
        InterfaceC0877l.f14859d0.getClass();
        C0874j c0874j = C0876k.f14845b;
        c3507s2.Z();
        if (c3507s2.f45925S) {
            c3507s2.k(c0874j);
        } else {
            c3507s2.j0();
        }
        C3474b.q(interfaceC3500o, d7, C0876k.f14849f);
        C3474b.q(interfaceC3500o, l11, C0876k.f14848e);
        C0872i c0872i = C0876k.f14850g;
        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(l10))) {
            AbstractC0032a.k(l10, c3507s2, l10, c0872i);
        }
        C3474b.q(interfaceC3500o, c2, C0876k.f14847d);
        t1 t1Var = this.f43856e;
        boolean z5 = ((u1) t1Var.f43756b.f44365h.getValue()) != u1.f43764a;
        long j10 = this.f43854c;
        Function0 function0 = this.f43855d;
        I0.c(j10, function0, z5, interfaceC3500o, 0);
        I0.b(this.f43857f, this.f43858g, function0, this.f43859h, this.f43860i, t1Var, this.f43861j, this.f43862k, this.f43863l, this.m, this.n, this.f43864o, this.f43865p, this.f43866q, interfaceC3500o, 70);
        c3507s2.p(true);
        return Unit.INSTANCE;
    }
}
