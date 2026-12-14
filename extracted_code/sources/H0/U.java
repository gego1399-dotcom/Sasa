package h0;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class U implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f45771a;

    public U(Function0 function0) {
        this.f45771a = LazyKt.lazy(function0);
    }

    @Override // h0.R0
    public final Object a(InterfaceC3489i0 interfaceC3489i0) {
        return this.f45771a.getValue();
    }
}
