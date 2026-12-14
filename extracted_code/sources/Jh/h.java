package Jh;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class h implements e {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f8517a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f8518b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f8519c = new AtomicBoolean(false);

    public h(ExecutorService executorService) {
        this.f8517a = executorService;
    }

    @Override // Jh.e
    public final void a(c cVar) {
        this.f8518b.add(cVar);
        this.f8517a.execute(new A2.a(3, this));
    }
}
