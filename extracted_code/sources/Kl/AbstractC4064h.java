package kl;

import dl.AbstractC3045h0;
import java.util.concurrent.Executor;

/* renamed from: kl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4064h extends AbstractC3045h0 {

    /* renamed from: b, reason: collision with root package name */
    public ExecutorC4059c f50778b;

    @Override // dl.AbstractC3045h0
    public final Executor T() {
        return this.f50778b;
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        ExecutorC4059c.c(this.f50778b, runnable, 6);
    }

    @Override // dl.AbstractC3026C
    public final void q(Aj.k kVar, Runnable runnable) {
        ExecutorC4059c.c(this.f50778b, runnable, 2);
    }
}
