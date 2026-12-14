package e0;

import D.C0248v;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class D extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43154c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f43155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4557b f43156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f43157f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f43158g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f43159h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f43160i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f43161j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f43162k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(int i10, C4557b c4557b, C4557b c4557b2, Function2 function2, Function2 function22, I.p0 p0Var, Function2 function23, int i11) {
        super(2);
        this.f43155d = i10;
        this.f43156e = c4557b;
        this.f43158g = c4557b2;
        this.f43159h = function2;
        this.f43160i = function22;
        this.f43161j = p0Var;
        this.f43162k = function23;
        this.f43157f = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43154c) {
            case 0:
                ((Number) obj2).intValue();
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) this.f43158g;
                A0.Q q5 = (A0.Q) this.f43159h;
                C3088B c3088b = (C3088B) this.f43160i;
                C c2 = (C) this.f43161j;
                C0248v c0248v = (C0248v) this.f43162k;
                AbstractC3106f1.b(interfaceC4837r, q5, c3088b, c2, c0248v, this.f43156e, (InterfaceC3500o) obj, C3474b.t(this.f43155d | 1), this.f43157f);
                break;
            default:
                ((Number) obj2).intValue();
                C4557b c4557b = (C4557b) this.f43158g;
                Function2 function2 = (Function2) this.f43159h;
                Function2 function22 = (Function2) this.f43160i;
                I.p0 p0Var = (I.p0) this.f43161j;
                Function2 function23 = (Function2) this.f43162k;
                AbstractC3121k1.b(this.f43155d, this.f43156e, c4557b, function2, function22, p0Var, function23, (InterfaceC3500o) obj, C3474b.t(this.f43157f | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(InterfaceC4837r interfaceC4837r, A0.Q q5, C3088B c3088b, C c2, C0248v c0248v, C4557b c4557b, int i10, int i11) {
        super(2);
        this.f43158g = interfaceC4837r;
        this.f43159h = q5;
        this.f43160i = c3088b;
        this.f43161j = c2;
        this.f43162k = c0248v;
        this.f43156e = c4557b;
        this.f43155d = i10;
        this.f43157f = i11;
    }
}
