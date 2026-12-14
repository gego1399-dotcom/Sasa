package P4;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class L implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O4.x f12258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f12259b;

    public L(O4.x xVar, ListenableFuture listenableFuture) {
        this.f12258a = xVar;
        this.f12259b = listenableFuture;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th2 = (Throwable) obj;
        if (th2 instanceof z) {
            this.f12258a.stop(((z) th2).f12351a);
        }
        this.f12259b.cancel(false);
        return Unit.INSTANCE;
    }
}
