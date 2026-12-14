package md;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: md.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4246w extends Ol.d {

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f51862b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f51863c;

    public C4246w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f51862b = atomicReferenceFieldUpdater;
        this.f51863c = atomicIntegerFieldUpdater;
    }

    @Override // Ol.d
    public final void n(C c2, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f51862b;
            if (atomicReferenceFieldUpdater.compareAndSet(c2, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(c2) == null);
    }

    @Override // Ol.d
    public final int p(C c2) {
        return this.f51863c.decrementAndGet(c2);
    }
}
