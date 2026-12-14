package ui;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class I implements U {

    /* renamed from: a, reason: collision with root package name */
    public final Kj.n f55865a;

    /* renamed from: b, reason: collision with root package name */
    public final U f55866b;

    public I(Kj.n interceptor, U u) {
        Intrinsics.d(interceptor, "interceptor");
        this.f55865a = interceptor;
        this.f55866b = u;
    }

    @Override // ui.U
    public final Object a(Bi.c cVar, Cj.c cVar2) {
        return this.f55865a.invoke(this.f55866b, cVar, cVar2);
    }
}
