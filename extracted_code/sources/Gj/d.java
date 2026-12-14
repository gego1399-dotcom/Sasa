package gj;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes4.dex */
public final class d extends AtomicReferenceArray implements b {

    /* renamed from: f, reason: collision with root package name */
    public static final Integer f45461f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: a, reason: collision with root package name */
    public final int f45462a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f45463b;

    /* renamed from: c, reason: collision with root package name */
    public long f45464c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f45465d;

    /* renamed from: e, reason: collision with root package name */
    public final int f45466e;

    public d(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f45462a = length() - 1;
        this.f45463b = new AtomicLong();
        this.f45465d = new AtomicLong();
        this.f45466e = Math.min(i10 / 4, f45461f.intValue());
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
        return this.f45463b.get() == this.f45465d.get();
    }

    @Override // gj.c
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicLong atomicLong = this.f45463b;
        long j10 = atomicLong.get();
        int i10 = this.f45462a;
        int i11 = ((int) j10) & i10;
        if (j10 >= this.f45464c) {
            long j11 = this.f45466e + j10;
            if (get(i10 & ((int) j11)) == null) {
                this.f45464c = j11;
            } else if (get(i11) != null) {
                return false;
            }
        }
        lazySet(i11, obj);
        atomicLong.lazySet(j10 + 1);
        return true;
    }

    @Override // gj.c
    public final Object poll() {
        AtomicLong atomicLong = this.f45465d;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f45462a;
        Object obj = get(i10);
        if (obj == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return obj;
    }
}
