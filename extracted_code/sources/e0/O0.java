package e0;

import h0.C3507s;
import h0.InterfaceC3500o;
import i1.InterfaceC3644G;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class O0 extends Lambda implements Kj.n {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f43380c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f43381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f43382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3644G f43383f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G.j f43384g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f43385h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function2 f43386i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function2 f43387j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function2 f43388k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function2 f43389l;
    public final /* synthetic */ y1 m;
    public final /* synthetic */ A0.Q n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(String str, boolean z5, boolean z6, InterfaceC3644G interfaceC3644G, G.j jVar, boolean z10, Function2 function2, Function2 function22, Function2 function23, Function2 function24, y1 y1Var, A0.Q q5) {
        super(3);
        this.f43380c = str;
        this.f43381d = z5;
        this.f43382e = z6;
        this.f43383f = interfaceC3644G;
        this.f43384g = jVar;
        this.f43385h = z10;
        this.f43386i = function2;
        this.f43387j = function22;
        this.f43388k = function23;
        this.f43389l = function24;
        this.m = y1Var;
        this.n = q5;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2 = (Function2) obj;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C3507s) interfaceC3500o).h(function2) ? 4 : 2;
        }
        if ((intValue & 19) == 18) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        N0 n02 = N0.f43364a;
        A0.Q q5 = this.n;
        boolean z5 = this.f43381d;
        boolean z6 = this.f43385h;
        G.j jVar = this.f43384g;
        y1 y1Var = this.m;
        n02.b(this.f43380c, function2, z5, this.f43382e, this.f43383f, jVar, z6, this.f43386i, this.f43387j, this.f43388k, this.f43389l, y1Var, null, p0.h.d(2108828640, new H(z5, z6, jVar, y1Var, q5), interfaceC3500o), interfaceC3500o, (intValue << 3) & 112, 14155776, 32768);
        return Unit.INSTANCE;
    }
}
