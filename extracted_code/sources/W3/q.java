package W3;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q0.InterfaceC4620c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class q extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17500c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f17501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f17503f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Object obj, Function2 function2, int i10, int i11) {
        super(2);
        this.f17500c = i11;
        this.f17502e = obj;
        this.f17503f = function2;
        this.f17501d = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f17500c;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Number) obj2).intValue();
        switch (i10) {
            case 0:
                Mj.a.j((InterfaceC4620c) this.f17502e, (C4557b) this.f17503f, interfaceC3500o, C3474b.t(this.f17501d | 1));
                break;
            default:
                pj.c.b((InterfaceC4837r) this.f17502e, this.f17503f, interfaceC3500o, C3474b.t(this.f17501d | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
