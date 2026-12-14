package dl;

import kotlin.Unit;

/* renamed from: dl.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC3037d0 implements Runnable, Comparable, Y {
    private volatile Object _heap;

    /* renamed from: a, reason: collision with root package name */
    public long f42985a;

    /* renamed from: b, reason: collision with root package name */
    public int f42986b = -1;

    public AbstractRunnableC3037d0(long j10) {
        this.f42985a = j10;
    }

    public final int b(long j10, C3039e0 c3039e0, AbstractC3041f0 abstractC3041f0) {
        synchronized (this) {
            if (this._heap == J.f42939b) {
                return 2;
            }
            synchronized (c3039e0) {
                try {
                    AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = c3039e0.f47261a;
                    AbstractRunnableC3037d0 abstractRunnableC3037d0 = abstractRunnableC3037d0Arr != null ? abstractRunnableC3037d0Arr[0] : null;
                    if (AbstractC3041f0.f42995h.get(abstractC3041f0) == 1) {
                        return 1;
                    }
                    if (abstractRunnableC3037d0 == null) {
                        c3039e0.f42989c = j10;
                    } else {
                        long j11 = abstractRunnableC3037d0.f42985a;
                        if (j11 - j10 < 0) {
                            j10 = j11;
                        }
                        if (j10 - c3039e0.f42989c > 0) {
                            c3039e0.f42989c = j10;
                        }
                    }
                    long j12 = this.f42985a;
                    long j13 = c3039e0.f42989c;
                    if (j12 - j13 < 0) {
                        this.f42985a = j13;
                    }
                    c3039e0.a(this);
                    return 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void c(C3039e0 c3039e0) {
        if (this._heap == J.f42939b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c3039e0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j10 = this.f42985a - ((AbstractRunnableC3037d0) obj).f42985a;
        if (j10 > 0) {
            return 1;
        }
        return j10 < 0 ? -1 : 0;
    }

    @Override // dl.Y
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                Od.w wVar = J.f42939b;
                if (obj == wVar) {
                    return;
                }
                C3039e0 c3039e0 = obj instanceof C3039e0 ? (C3039e0) obj : null;
                if (c3039e0 != null) {
                    synchronized (c3039e0) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof il.x ? (il.x) obj2 : null) != null) {
                            c3039e0.b(this.f42986b);
                        }
                    }
                }
                this._heap = wVar;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return Rh.C.r(new StringBuilder("Delayed[nanos="), this.f42985a, ']');
    }
}
