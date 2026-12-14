package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class W implements dl.G {

    /* renamed from: a, reason: collision with root package name */
    public final G f47665a;

    /* renamed from: b, reason: collision with root package name */
    public final Aj.k f47666b;

    public W(G g8, Aj.k coroutineContext) {
        Intrinsics.d(coroutineContext, "coroutineContext");
        this.f47665a = g8;
        this.f47666b = coroutineContext;
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f47666b;
    }
}
