package Ui;

import j0.f;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class b implements c {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f16235e = AtomicLongFieldUpdater.newUpdater(b.class, "top");

    /* renamed from: a, reason: collision with root package name */
    public final int f16236a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16237b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceArray f16238c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f16239d;
    private volatile /* synthetic */ long top;

    public b(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(f.f(i10, "capacity should be positive but it is ").toString());
        }
        if (i10 > 536870911) {
            throw new IllegalArgumentException(f.f(i10, "capacity should be less or equal to 536870911 but it is ").toString());
        }
        this.top = 0L;
        int highestOneBit = Integer.highestOneBit((i10 * 4) - 1) * 2;
        this.f16236a = highestOneBit;
        this.f16237b = Integer.numberOfLeadingZeros(highestOneBit) + 1;
        int i11 = highestOneBit + 1;
        this.f16238c = new AtomicReferenceArray(i11);
        this.f16239d = new int[i11];
    }

    public Object a(Object obj) {
        return obj;
    }

    public abstract Object b();

    public final Object c() {
        long j10;
        int i10;
        b bVar;
        long j11;
        do {
            j10 = this.top;
            if (j10 != 0) {
                j11 = ((j10 >> 32) & 4294967295L) + 1;
                i10 = (int) (4294967295L & j10);
                if (i10 != 0) {
                    bVar = this;
                }
            }
            i10 = 0;
            bVar = this;
            break;
        } while (!f16235e.compareAndSet(bVar, j10, (j11 << 32) | this.f16239d[i10]));
        if (i10 == 0) {
            return null;
        }
        return bVar.f16238c.getAndSet(i10, null);
    }

    @Override // Ui.c
    public final void c2(Object instance) {
        long j10;
        long j11;
        Intrinsics.d(instance, "instance");
        Intrinsics.d(instance, "instance");
        int identityHashCode = ((System.identityHashCode(instance) * (-1640531527)) >>> this.f16237b) + 1;
        for (int i10 = 0; i10 < 8; i10++) {
            AtomicReferenceArray atomicReferenceArray = this.f16238c;
            while (!atomicReferenceArray.compareAndSet(identityHashCode, null, instance)) {
                if (atomicReferenceArray.get(identityHashCode) != null) {
                    identityHashCode--;
                    if (identityHashCode == 0) {
                        identityHashCode = this.f16236a;
                    }
                }
            }
            if (identityHashCode <= 0) {
                throw new IllegalArgumentException("index should be positive");
            }
            do {
                j10 = this.top;
                j11 = ((((j10 >> 32) & 4294967295L) + 1) << 32) | identityHashCode;
                this.f16239d[identityHashCode] = (int) (4294967295L & j10);
            } while (!f16235e.compareAndSet(this, j10, j11));
            return;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        while (c() != null) {
        }
    }

    @Override // Ui.c
    public final Object k1() {
        Object c2 = c();
        return c2 != null ? a(c2) : b();
    }
}
