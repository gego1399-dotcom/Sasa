package j5;

import androidx.lifecycle.InterfaceC1348w;
import androidx.lifecycle.InterfaceC1349x;
import dl.C3049j0;
import dl.E0;
import dl.InterfaceC3061p0;
import dl.J;
import dl.W;
import java.util.concurrent.CancellationException;
import kl.C4061e;
import l5.C4142a;

/* loaded from: classes3.dex */
public final class s extends p {

    /* renamed from: a, reason: collision with root package name */
    public final a5.g f49925a;

    /* renamed from: b, reason: collision with root package name */
    public final j f49926b;

    /* renamed from: c, reason: collision with root package name */
    public final C4142a f49927c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.r f49928d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3061p0 f49929e;

    public s(a5.g gVar, j jVar, C4142a c4142a, androidx.lifecycle.r rVar, InterfaceC3061p0 interfaceC3061p0) {
        this.f49925a = gVar;
        this.f49926b = jVar;
        this.f49927c = c4142a;
        this.f49928d = rVar;
        this.f49929e = interfaceC3061p0;
    }

    @Override // j5.p
    public final void b() {
        C4142a c4142a = this.f49927c;
        if (c4142a.f51282b.isAttachedToWindow()) {
            return;
        }
        t c2 = n5.f.c(c4142a.f51282b);
        s sVar = c2.f49933d;
        if (sVar != null) {
            androidx.lifecycle.r rVar = sVar.f49928d;
            sVar.f49929e.b(null);
            C4142a c4142a2 = sVar.f49927c;
            if (c4142a2 instanceof InterfaceC1348w) {
                rVar.c(c4142a2);
            }
            rVar.c(sVar);
        }
        c2.f49933d = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // j5.p
    public final void d() {
        androidx.lifecycle.r rVar = this.f49928d;
        rVar.a(this);
        C4142a c4142a = this.f49927c;
        if (c4142a instanceof InterfaceC1348w) {
            C4142a c4142a2 = c4142a;
            rVar.c(c4142a2);
            rVar.a(c4142a2);
        }
        t c2 = n5.f.c(c4142a.f51282b);
        s sVar = c2.f49933d;
        if (sVar != null) {
            androidx.lifecycle.r rVar2 = sVar.f49928d;
            sVar.f49929e.b(null);
            C4142a c4142a3 = sVar.f49927c;
            if (c4142a3 instanceof InterfaceC1348w) {
                rVar2.c(c4142a3);
            }
            rVar2.c(sVar);
        }
        c2.f49933d = this;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(InterfaceC1349x interfaceC1349x) {
        t c2 = n5.f.c(this.f49927c.f51282b);
        synchronized (c2) {
            E0 e02 = c2.f49932c;
            if (e02 != null) {
                e02.b(null);
            }
            C3049j0 c3049j0 = C3049j0.f43008a;
            C4061e c4061e = W.f42970a;
            c2.f49932c = J.x(c3049j0, il.o.f47249a.f44245e, null, new S7.f(c2, null, 14), 2);
            c2.f49931b = null;
        }
    }
}
