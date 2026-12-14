package ej;

import aj.EnumC1156b;
import java.util.concurrent.TimeUnit;

/* renamed from: ej.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3218a extends Wi.f {

    /* renamed from: a, reason: collision with root package name */
    public final Xi.a f44182a;

    /* renamed from: b, reason: collision with root package name */
    public final Xi.a f44183b;

    /* renamed from: c, reason: collision with root package name */
    public final Xi.a f44184c;

    /* renamed from: d, reason: collision with root package name */
    public final c f44185d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f44186e;

    public C3218a(c cVar) {
        this.f44185d = cVar;
        Xi.a aVar = new Xi.a(1);
        this.f44182a = aVar;
        Xi.a aVar2 = new Xi.a(0);
        this.f44183b = aVar2;
        Xi.a aVar3 = new Xi.a(1);
        this.f44184c = aVar3;
        aVar3.c(aVar);
        aVar3.c(aVar2);
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f44186e;
    }

    @Override // Wi.f
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f44186e ? EnumC1156b.f19996a : this.f44185d.e(runnable, j10, timeUnit, this.f44183b);
    }

    @Override // Wi.f
    public final void d(dj.h hVar) {
        if (this.f44186e) {
            return;
        }
        this.f44185d.e(hVar, 0L, TimeUnit.MILLISECONDS, this.f44182a);
    }

    @Override // Xi.b
    public final void dispose() {
        if (this.f44186e) {
            return;
        }
        this.f44186e = true;
        this.f44184c.dispose();
    }
}
