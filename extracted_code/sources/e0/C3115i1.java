package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: e0.i1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3115i1 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4557b f43623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f43624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f43625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function2 f43626g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f43627h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f43628i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f43629j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I.p0 f43630k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C4557b f43631l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3115i1(InterfaceC4837r interfaceC4837r, C4557b c4557b, Function2 function2, Function2 function22, Function2 function23, int i10, long j10, long j11, I.p0 p0Var, C4557b c4557b2, int i11, int i12) {
        super(2);
        this.f43622c = interfaceC4837r;
        this.f43623d = c4557b;
        this.f43624e = function2;
        this.f43625f = function22;
        this.f43626g = function23;
        this.f43627h = i10;
        this.f43628i = j10;
        this.f43629j = j11;
        this.f43630k = p0Var;
        this.f43631l = c4557b2;
        this.m = i11;
        this.n = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(this.m | 1);
        int i10 = this.n;
        AbstractC3121k1.a(this.f43622c, this.f43623d, this.f43624e, this.f43625f, this.f43626g, this.f43627h, this.f43628i, this.f43629j, this.f43630k, this.f43631l, (InterfaceC3500o) obj, t9, i10);
        return Unit.INSTANCE;
    }
}
