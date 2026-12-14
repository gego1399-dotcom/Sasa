package e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class Z0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43502c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f43503d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(Q0.b0 b0Var, int i10) {
        super(1);
        this.f43502c = b0Var;
        this.f43503d = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0.f((Q0.a0) obj, this.f43502c, 0, -this.f43503d);
        return Unit.INSTANCE;
    }
}
