package L0;

import S0.I0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class h extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9534c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Ref.ObjectRef objectRef) {
        super(1);
        this.f9534c = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z5;
        Object obj2 = (I0) obj;
        if (((AbstractC4836q) obj2).f54998a.n) {
            this.f9534c.f50892a = obj2;
            z5 = false;
        } else {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }
}
