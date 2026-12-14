package dj;

import aj.EnumC1155a;
import gj.InterfaceC3400a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class d extends AtomicReference implements Wi.d {

    /* renamed from: a, reason: collision with root package name */
    public final e f42692a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f42693b;

    /* renamed from: c, reason: collision with root package name */
    public volatile gj.c f42694c;

    /* renamed from: d, reason: collision with root package name */
    public int f42695d;

    public d(e eVar) {
        this.f42692a = eVar;
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        if (EnumC1155a.e(this, bVar) && (bVar instanceof InterfaceC3400a)) {
            InterfaceC3400a interfaceC3400a = (InterfaceC3400a) bVar;
            int b7 = interfaceC3400a.b();
            if (b7 == 1) {
                this.f42695d = b7;
                this.f42694c = interfaceC3400a;
                this.f42693b = true;
                this.f42692a.f();
                return;
            }
            if (b7 == 2) {
                this.f42695d = b7;
                this.f42694c = interfaceC3400a;
            }
        }
    }

    @Override // Wi.d
    public final void onComplete() {
        this.f42693b = true;
        this.f42692a.f();
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (this.f42692a.f42703g.a(th2)) {
            e eVar = this.f42692a;
            eVar.getClass();
            eVar.e();
            this.f42693b = true;
            this.f42692a.f();
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (this.f42695d != 0) {
            this.f42692a.f();
            return;
        }
        e eVar = this.f42692a;
        if (eVar.get() == 0 && eVar.compareAndSet(0, 1)) {
            eVar.f42697a.onNext(obj);
            if (eVar.decrementAndGet() == 0) {
                return;
            }
        } else {
            gj.c cVar = this.f42694c;
            if (cVar == null) {
                cVar = new gj.e(eVar.f42700d);
                this.f42694c = cVar;
            }
            cVar.offer(obj);
            if (eVar.getAndIncrement() != 0) {
                return;
            }
        }
        eVar.g();
    }
}
