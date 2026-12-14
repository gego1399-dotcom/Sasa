package P;

import h0.C3474b;
import h0.InterfaceC3500o;
import i1.InterfaceC3644G;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: P.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0667k implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11845a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f11846b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11847c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1.M f11848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3644G f11849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f11850f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G.j f11851g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A0.T f11852h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f11853i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11854j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11855k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X f11856l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ C4557b n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11857o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f11858p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11859q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11860r;

    public /* synthetic */ C0667k(i1.w wVar, Function1 function1, InterfaceC4837r interfaceC4837r, d1.M m, InterfaceC3644G interfaceC3644G, Function1 function12, G.j jVar, A0.T t9, boolean z5, int i10, int i11, i1.k kVar, X x10, boolean z6, C4557b c4557b, int i12, int i13) {
        this.f11859q = wVar;
        this.f11846b = function1;
        this.f11847c = interfaceC4837r;
        this.f11848d = m;
        this.f11849e = interfaceC3644G;
        this.f11850f = function12;
        this.f11851g = jVar;
        this.f11852h = t9;
        this.f11853i = z5;
        this.f11854j = i10;
        this.f11855k = i11;
        this.f11860r = kVar;
        this.f11856l = x10;
        this.m = z6;
        this.n = c4557b;
        this.f11857o = i12;
        this.f11858p = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11845a) {
            case 0:
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(this.f11857o | 1);
                AbstractC0668l.a((String) this.f11859q, this.f11846b, this.f11847c, this.f11853i, this.f11848d, (Y) this.f11860r, this.f11856l, this.m, this.f11854j, this.f11855k, this.f11849e, this.f11850f, this.f11851g, this.f11852h, this.n, (InterfaceC3500o) obj, t9, this.f11858p);
                break;
            default:
                ((Integer) obj2).getClass();
                int t10 = C3474b.t(this.f11857o | 1);
                int t11 = C3474b.t(this.f11858p);
                W.g((i1.w) this.f11859q, this.f11846b, this.f11847c, this.f11848d, this.f11849e, this.f11850f, this.f11851g, this.f11852h, this.f11853i, this.f11854j, this.f11855k, (i1.k) this.f11860r, this.f11856l, this.m, this.n, (InterfaceC3500o) obj, t10, t11);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C0667k(String str, Function1 function1, InterfaceC4837r interfaceC4837r, boolean z5, d1.M m, Y y6, X x10, boolean z6, int i10, int i11, InterfaceC3644G interfaceC3644G, Function1 function12, G.j jVar, A0.T t9, C4557b c4557b, int i12, int i13) {
        this.f11859q = str;
        this.f11846b = function1;
        this.f11847c = interfaceC4837r;
        this.f11853i = z5;
        this.f11848d = m;
        this.f11860r = y6;
        this.f11856l = x10;
        this.m = z6;
        this.f11854j = i10;
        this.f11855k = i11;
        this.f11849e = interfaceC3644G;
        this.f11850f = function12;
        this.f11851g = jVar;
        this.f11852h = t9;
        this.n = c4557b;
        this.f11857o = i12;
        this.f11858p = i13;
    }
}
