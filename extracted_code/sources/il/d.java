package il;

import dl.G;

/* loaded from: classes.dex */
public final class d implements G {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f47216a;

    public d(Aj.k kVar) {
        this.f47216a = kVar;
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f47216a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f47216a + ')';
    }
}
