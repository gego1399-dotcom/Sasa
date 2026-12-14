package nl;

import F.C0358t;
import Kj.n;
import Od.w;
import W7.p;
import dl.C3056n;
import dl.InterfaceC3054m;
import dl.R0;
import fl.C3321b;
import il.s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* renamed from: nl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4451b implements InterfaceC3054m, R0 {

    /* renamed from: a, reason: collision with root package name */
    public final C3056n f53291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4452c f53292b;

    public C4451b(C4452c c4452c, C3056n c3056n) {
        this.f53292b = c4452c;
        this.f53291a = c3056n;
    }

    @Override // dl.InterfaceC3054m
    public final boolean a(Throwable th2) {
        return this.f53291a.a(th2);
    }

    @Override // dl.R0
    public final void b(s sVar, int i10) {
        this.f53291a.b(sVar, i10);
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return this.f53291a.f43017e;
    }

    @Override // dl.InterfaceC3054m
    public final boolean i() {
        return this.f53291a.i();
    }

    @Override // dl.InterfaceC3054m
    public final void j(Object obj, n nVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4452c.f53293h;
        C4452c c4452c = this.f53292b;
        atomicReferenceFieldUpdater.set(c4452c, null);
        p pVar = new p(29, c4452c, this);
        C3056n c3056n = this.f53291a;
        c3056n.B((Unit) obj, c3056n.f42968c, new C0358t(10, pVar));
    }

    @Override // dl.InterfaceC3054m
    public final w o(Object obj, n nVar) {
        C4452c c4452c = this.f53292b;
        C3321b c3321b = new C3321b(c4452c, this);
        w E10 = this.f53291a.E((Unit) obj, c3321b);
        if (E10 != null) {
            C4452c.f53293h.set(c4452c, null);
        }
        return E10;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f53291a.resumeWith(obj);
    }

    @Override // dl.InterfaceC3054m
    public final void x(Object obj) {
        this.f53291a.x(obj);
    }
}
