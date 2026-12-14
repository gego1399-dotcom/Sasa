package md;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: md.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4225a extends AbstractRunnableC4227c {
    @Override // md.AbstractRunnableC4227c
    public final Object r(Object obj, Throwable th2) {
        InterfaceC4223A interfaceC4223A = (InterfaceC4223A) obj;
        ListenableFuture apply = interfaceC4223A.apply(th2);
        P4.y.q(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC4223A);
        return apply;
    }

    @Override // md.AbstractRunnableC4227c
    public final void s(Object obj) {
        n((ListenableFuture) obj);
    }
}
