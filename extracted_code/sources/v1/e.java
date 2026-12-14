package v1;

import Rd.A0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class e extends A0 {

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f56584b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f56585c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f56586d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f56587e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f56588f;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f56584b = atomicReferenceFieldUpdater;
        this.f56585c = atomicReferenceFieldUpdater2;
        this.f56586d = atomicReferenceFieldUpdater3;
        this.f56587e = atomicReferenceFieldUpdater4;
        this.f56588f = atomicReferenceFieldUpdater5;
    }

    @Override // Rd.A0
    public final void M(g gVar, g gVar2) {
        this.f56585c.lazySet(gVar, gVar2);
    }

    @Override // Rd.A0
    public final void N(g gVar, Thread thread) {
        this.f56584b.lazySet(gVar, thread);
    }

    @Override // Rd.A0
    public final boolean d(h hVar, d dVar, d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f56587e;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    @Override // Rd.A0
    public final boolean e(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f56588f;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    @Override // Rd.A0
    public final boolean f(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f56586d;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }
}
