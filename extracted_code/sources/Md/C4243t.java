package md;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: md.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4243t extends AbstractRunnableC4245v {
    @Override // md.AbstractRunnableC4245v
    public final Object p(Object obj, Object obj2) {
        InterfaceC4223A interfaceC4223A = (InterfaceC4223A) obj;
        ListenableFuture apply = interfaceC4223A.apply(obj2);
        P4.y.q(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC4223A);
        return apply;
    }

    @Override // md.AbstractRunnableC4245v
    public final void q(Object obj) {
        n((ListenableFuture) obj);
    }
}
