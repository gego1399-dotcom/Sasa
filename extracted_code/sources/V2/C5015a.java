package v2;

import Aj.k;
import dl.G;
import dl.J;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: v2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5015a implements AutoCloseable, G {

    /* renamed from: a, reason: collision with root package name */
    public final k f56608a;

    public C5015a(k coroutineContext) {
        Intrinsics.d(coroutineContext, "coroutineContext");
        this.f56608a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        J.g(this.f56608a, null);
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        return this.f56608a;
    }
}
