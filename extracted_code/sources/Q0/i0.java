package Q0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class i0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f12623c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f12624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f12625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12626f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(n0 n0Var, InterfaceC4837r interfaceC4837r, Function2 function2, int i10) {
        super(2);
        this.f12623c = n0Var;
        this.f12624d = interfaceC4837r;
        this.f12625e = function2;
        this.f12626f = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(this.f12626f | 1);
        j0.a(this.f12623c, this.f12624d, this.f12625e, (InterfaceC3500o) obj, t9);
        return Unit.INSTANCE;
    }
}
