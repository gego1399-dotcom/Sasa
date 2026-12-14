package dl;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3044h extends AbstractC3030a {

    /* renamed from: d, reason: collision with root package name */
    public final Thread f43003d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC3043g0 f43004e;

    public C3044h(Aj.k kVar, Thread thread, AbstractC3043g0 abstractC3043g0) {
        super(kVar, true, true);
        this.f43003d = thread;
        this.f43004e = abstractC3043g0;
    }

    @Override // dl.w0
    public final void y(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f43003d;
        if (Intrinsics.areEqual(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
