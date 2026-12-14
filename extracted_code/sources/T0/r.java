package T0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class r extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f15443c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Ref.ObjectRef objectRef) {
        super(1);
        this.f15443c = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f15443c.f50892a = (y0.x) obj;
        return Boolean.TRUE;
    }
}
