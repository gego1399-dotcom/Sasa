package hl;

import kotlin.coroutines.Continuation;

/* renamed from: hl.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3610B implements Continuation, Cj.d {

    /* renamed from: a, reason: collision with root package name */
    public final Continuation f46433a;

    /* renamed from: b, reason: collision with root package name */
    public final Aj.k f46434b;

    public C3610B(Aj.k kVar, Continuation continuation) {
        this.f46433a = continuation;
        this.f46434b = kVar;
    }

    @Override // Cj.d
    public final Cj.d getCallerFrame() {
        Continuation continuation = this.f46433a;
        if (continuation instanceof Cj.d) {
            return (Cj.d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return this.f46434b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f46433a.resumeWith(obj);
    }
}
