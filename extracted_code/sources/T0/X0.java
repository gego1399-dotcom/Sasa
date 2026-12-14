package T0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class X0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f15337c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(Ref.ObjectRef objectRef) {
        super(0);
        this.f15337c = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((Function0) this.f15337c.f50892a).invoke();
        return Unit.INSTANCE;
    }
}
