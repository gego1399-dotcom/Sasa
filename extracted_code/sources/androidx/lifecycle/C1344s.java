package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1344s implements InterfaceC1347v, dl.G {

    /* renamed from: a, reason: collision with root package name */
    public final r f21747a;

    /* renamed from: b, reason: collision with root package name */
    public final Aj.k f21748b;

    public C1344s(r rVar, Aj.k coroutineContext) {
        Intrinsics.d(coroutineContext, "coroutineContext");
        this.f21747a = rVar;
        this.f21748b = coroutineContext;
        if (rVar.b() == EnumC1343q.f21740a) {
            dl.J.g(coroutineContext, null);
        }
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        r rVar = this.f21747a;
        if (rVar.b().compareTo(EnumC1343q.f21740a) <= 0) {
            rVar.c(this);
            dl.J.g(this.f21748b, null);
        }
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f21748b;
    }
}
