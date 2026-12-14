package kotlin;

import kotlin.coroutines.Continuation;
import yl.y;

/* loaded from: classes4.dex */
public final class b implements Continuation {

    /* renamed from: a, reason: collision with root package name */
    public y f50807a;

    /* renamed from: b, reason: collision with root package name */
    public Unit f50808b;

    /* renamed from: c, reason: collision with root package name */
    public Continuation f50809c;

    /* renamed from: d, reason: collision with root package name */
    public Object f50810d;

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return Aj.l.f841a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f50809c = null;
        this.f50810d = obj;
    }
}
