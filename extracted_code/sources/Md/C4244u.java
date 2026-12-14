package md;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: md.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4244u extends AbstractRunnableC4245v {
    public C4244u(ListenableFuture listenableFuture, gd.e eVar) {
        super(listenableFuture, eVar);
    }

    @Override // md.AbstractRunnableC4245v
    public final Object p(Object obj, Object obj2) {
        return ((gd.e) obj).apply(obj2);
    }

    @Override // md.AbstractRunnableC4245v
    public final void q(Object obj) {
        l(obj);
    }
}
