package gj;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes4.dex */
public final class e implements b {

    /* renamed from: i, reason: collision with root package name */
    public static final int f45467i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j, reason: collision with root package name */
    public static final Object f45468j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f45469a;

    /* renamed from: b, reason: collision with root package name */
    public final int f45470b;

    /* renamed from: c, reason: collision with root package name */
    public long f45471c;

    /* renamed from: d, reason: collision with root package name */
    public final int f45472d;

    /* renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray f45473e;

    /* renamed from: f, reason: collision with root package name */
    public final int f45474f;

    /* renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray f45475g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicLong f45476h;

    public e(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f45469a = atomicLong;
        this.f45476h = new AtomicLong();
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = numberOfLeadingZeros - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(numberOfLeadingZeros + 1);
        this.f45473e = atomicReferenceArray;
        this.f45472d = i11;
        this.f45470b = Math.min(numberOfLeadingZeros / 4, f45467i);
        this.f45475g = atomicReferenceArray;
        this.f45474f = i11;
        this.f45471c = numberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    @Override // gj.c
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // gj.c
    public final boolean isEmpty() {
        return this.f45469a.get() == this.f45476h.get();
    }

    @Override // gj.c
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f45473e;
        AtomicLong atomicLong = this.f45469a;
        long j10 = atomicLong.get();
        int i10 = this.f45472d;
        int i11 = ((int) j10) & i10;
        if (j10 < this.f45471c) {
            atomicReferenceArray.lazySet(i11, obj);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j11 = this.f45470b + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            this.f45471c = j11 - 1;
            atomicReferenceArray.lazySet(i11, obj);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j12 = j10 + 1;
        if (atomicReferenceArray.get(((int) j12) & i10) == null) {
            atomicReferenceArray.lazySet(i11, obj);
            atomicLong.lazySet(j12);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f45473e = atomicReferenceArray2;
        this.f45471c = (j10 + i10) - 1;
        atomicReferenceArray2.lazySet(i11, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i11, f45468j);
        atomicLong.lazySet(j12);
        return true;
    }

    @Override // gj.c
    public final Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f45475g;
        AtomicLong atomicLong = this.f45476h;
        long j10 = atomicLong.get();
        int i10 = this.f45474f;
        int i11 = ((int) j10) & i10;
        Object obj = atomicReferenceArray.get(i11);
        boolean z5 = obj == f45468j;
        if (obj != null && !z5) {
            atomicReferenceArray.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
            return obj;
        }
        if (!z5) {
            return null;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        this.f45475g = atomicReferenceArray2;
        Object obj2 = atomicReferenceArray2.get(i11);
        if (obj2 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return obj2;
    }
}
