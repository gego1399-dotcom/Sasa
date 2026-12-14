package y0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class k extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f57992c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f57993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Ref.ObjectRef objectRef, int i10) {
        super(1);
        this.f57992c = objectRef;
        this.f57993d = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean valueOf = Boolean.valueOf(((x) obj).O0(this.f57993d));
        this.f57992c.f50892a = valueOf;
        return valueOf;
    }
}
