package A;

import B.I0;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class C extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f3c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f4d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f5e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f6f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f7g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function2 f8h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C4557b f9i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(I0 i02, Function1 function1, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, Function2 function2, C4557b c4557b, int i10) {
        super(2);
        this.f3c = i02;
        this.f4d = function1;
        this.f5e = interfaceC4837r;
        this.f6f = e0Var;
        this.f7g = f0Var;
        this.f8h = function2;
        this.f9i = c4557b;
        this.f10j = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.animation.b.a(this.f3c, this.f4d, this.f5e, this.f6f, this.f7g, this.f8h, this.f9i, (InterfaceC3500o) obj, C3474b.t(this.f10j | 1));
        return Unit.INSTANCE;
    }
}
