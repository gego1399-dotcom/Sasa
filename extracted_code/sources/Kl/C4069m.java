package kl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: kl.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4069m {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f50789b = AtomicReferenceFieldUpdater.newUpdater(C4069m.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f50790c = AtomicIntegerFieldUpdater.newUpdater(C4069m.class, "producerIndex$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f50791d = AtomicIntegerFieldUpdater.newUpdater(C4069m.class, "consumerIndex$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f50792e = AtomicIntegerFieldUpdater.newUpdater(C4069m.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f50793a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    public final AbstractRunnableC4065i a(AbstractRunnableC4065i abstractRunnableC4065i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f50790c;
        if (atomicIntegerFieldUpdater.get(this) - f50791d.get(this) == 127) {
            return abstractRunnableC4065i;
        }
        if (abstractRunnableC4065i.f50780b) {
            f50792e.incrementAndGet(this);
        }
        int i10 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f50793a;
            if (atomicReferenceArray.get(i10) == null) {
                atomicReferenceArray.lazySet(i10, abstractRunnableC4065i);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final AbstractRunnableC4065i b() {
        AbstractRunnableC4065i abstractRunnableC4065i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f50791d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f50790c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (abstractRunnableC4065i = (AbstractRunnableC4065i) this.f50793a.getAndSet(i11, null)) != null) {
                if (abstractRunnableC4065i.f50780b) {
                    f50792e.decrementAndGet(this);
                }
                return abstractRunnableC4065i;
            }
        }
    }

    public final AbstractRunnableC4065i c(int i10, boolean z5) {
        int i11 = i10 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f50793a;
        AbstractRunnableC4065i abstractRunnableC4065i = (AbstractRunnableC4065i) atomicReferenceArray.get(i11);
        if (abstractRunnableC4065i != null && abstractRunnableC4065i.f50780b == z5) {
            while (!atomicReferenceArray.compareAndSet(i11, abstractRunnableC4065i, null)) {
                if (atomicReferenceArray.get(i11) != abstractRunnableC4065i) {
                }
            }
            if (z5) {
                f50792e.decrementAndGet(this);
            }
            return abstractRunnableC4065i;
        }
        return null;
    }
}
