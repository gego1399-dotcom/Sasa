package md;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: md.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4232h extends P4.y {

    /* renamed from: k, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f51840k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f51841l;
    public final AtomicReferenceFieldUpdater m;
    public final AtomicReferenceFieldUpdater n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f51842o;

    public C4232h(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(23);
        this.f51840k = atomicReferenceFieldUpdater;
        this.f51841l = atomicReferenceFieldUpdater2;
        this.m = atomicReferenceFieldUpdater3;
        this.n = atomicReferenceFieldUpdater4;
        this.f51842o = atomicReferenceFieldUpdater5;
    }

    @Override // P4.y
    public final C4231g U(AbstractC4242s abstractC4242s) {
        return (C4231g) this.n.getAndSet(abstractC4242s, C4231g.f51836d);
    }

    @Override // P4.y
    public final r V(AbstractC4242s abstractC4242s) {
        return (r) this.m.getAndSet(abstractC4242s, r.f51849c);
    }

    @Override // P4.y
    public final boolean c(AbstractC4242s abstractC4242s, C4231g c4231g, C4231g c4231g2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.n;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC4242s, c4231g, c4231g2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC4242s) == c4231g);
        return false;
    }

    @Override // P4.y
    public final boolean d(AbstractC4242s abstractC4242s, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f51842o;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC4242s, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC4242s) == obj);
        return false;
    }

    @Override // P4.y
    public final boolean e(AbstractC4242s abstractC4242s, r rVar, r rVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.m;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC4242s, rVar, rVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC4242s) == rVar);
        return false;
    }

    @Override // P4.y
    public final void y0(r rVar, r rVar2) {
        this.f51841l.lazySet(rVar, rVar2);
    }

    @Override // P4.y
    public final void z0(r rVar, Thread thread) {
        this.f51840k.lazySet(rVar, thread);
    }
}
