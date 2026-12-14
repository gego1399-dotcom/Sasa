package dl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* renamed from: dl.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3057n0 extends AbstractC3066s0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43018f = AtomicIntegerFieldUpdater.newUpdater(C3057n0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f43019e;

    public C3057n0(Function1 function1) {
        this.f43019e = function1;
    }

    @Override // dl.AbstractC3066s0
    public final boolean j() {
        return true;
    }

    @Override // dl.AbstractC3066s0
    public final void k(Throwable th2) {
        if (f43018f.compareAndSet(this, 0, 1)) {
            this.f43019e.invoke(th2);
        }
    }
}
