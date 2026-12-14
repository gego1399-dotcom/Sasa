package e0;

import B.C0124a;
import P.AbstractC0668l;
import V3.C0989t;
import a1.AbstractC1115o;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import h0.C3507s;
import h0.InterfaceC3500o;
import i1.InterfaceC3644G;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import q1.InterfaceC4633e;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class P0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43392c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f43393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f43394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f43395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y1 f43396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f43397h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0124a f43398i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f43399j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d1.M f43400k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ P.Y f43401l;
    public final /* synthetic */ P.X m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f43402o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f43403p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3644G f43404q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ G.j f43405r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Function2 f43406s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Function2 f43407t;
    public final /* synthetic */ Function2 u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ A0.Q f43408v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(InterfaceC4837r interfaceC4837r, Function2 function2, InterfaceC4633e interfaceC4633e, boolean z5, y1 y1Var, String str, C0124a c0124a, boolean z6, d1.M m, P.Y y6, P.X x10, boolean z10, int i10, int i11, InterfaceC3644G interfaceC3644G, G.j jVar, Function2 function22, Function2 function23, Function2 function24, A0.Q q5) {
        super(2);
        this.f43392c = interfaceC4837r;
        this.f43393d = function2;
        this.f43394e = interfaceC4633e;
        this.f43395f = z5;
        this.f43396g = y1Var;
        this.f43397h = str;
        this.f43398i = c0124a;
        this.f43399j = z6;
        this.f43400k = m;
        this.f43401l = y6;
        this.m = x10;
        this.n = z10;
        this.f43402o = i10;
        this.f43403p = i11;
        this.f43404q = interfaceC3644G;
        this.f43405r = jVar;
        this.f43406s = function22;
        this.f43407t = function23;
        this.u = function24;
        this.f43408v = q5;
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
        Function2 function2 = this.f43393d;
        InterfaceC4837r interfaceC4837r = C4834o.f54997a;
        if (function2 != null) {
            interfaceC4837r = androidx.compose.foundation.layout.b.i(AbstractC1115o.a(interfaceC4837r, true, C3107g.f43591h), BitmapDescriptorFactory.HUE_RED, this.f43394e.m(T0.f43458b), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
        }
        InterfaceC4837r d7 = this.f43392c.d(interfaceC4837r);
        String A9 = im.c.A(interfaceC3500o, R.string.default_error_message);
        float f6 = f0.K.f44313b;
        if (this.f43395f) {
            d7 = AbstractC1115o.a(d7, false, new C0989t(A9, 5));
        }
        InterfaceC4837r a2 = androidx.compose.foundation.layout.c.a(d7, N0.f43366c, N0.f43365b);
        y1 y1Var = this.f43396g;
        boolean z5 = this.f43395f;
        A0.T t9 = new A0.T(z5 ? y1Var.f43837j : y1Var.f43836i);
        Function2 function22 = this.u;
        A0.Q q5 = this.f43408v;
        String str = this.f43397h;
        boolean z6 = this.f43399j;
        boolean z10 = this.n;
        InterfaceC3644G interfaceC3644G = this.f43404q;
        G.j jVar = this.f43405r;
        AbstractC0668l.a(str, this.f43398i, a2, z6, this.f43400k, this.f43401l, this.m, z10, this.f43402o, this.f43403p, interfaceC3644G, null, jVar, t9, p0.h.d(1474611661, new O0(str, z6, z10, interfaceC3644G, jVar, z5, this.f43393d, this.f43406s, this.f43407t, function22, y1Var, q5), interfaceC3500o), interfaceC3500o, 0, 4096);
        return Unit.INSTANCE;
    }
}
