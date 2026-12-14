package A;

import B.I0;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class L extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f53c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f54d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f55e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f56f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C4557b f57g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f58h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(I0 i02, Function1 function1, e0 e0Var, f0 f0Var, C4557b c4557b, int i10) {
        super(2);
        this.f53c = i02;
        this.f54d = function1;
        this.f55e = e0Var;
        this.f56f = f0Var;
        this.f57g = c4557b;
        this.f58h = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.animation.b.e(this.f53c, this.f54d, this.f55e, this.f56f, this.f57g, (InterfaceC3500o) obj, C3474b.t(this.f58h | 1));
        return Unit.INSTANCE;
    }
}
