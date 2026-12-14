package nc;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: nc.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4378e0 extends FutureTask implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f52603a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f52604b;

    /* renamed from: c, reason: collision with root package name */
    public final String f52605c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4384g0 f52606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4378e0(C4384g0 c4384g0, Runnable runnable, boolean z5, String str) {
        super(runnable, null);
        this.f52606d = c4384g0;
        Preconditions.checkNotNull(str);
        long andIncrement = C4384g0.f52631l.getAndIncrement();
        this.f52603a = andIncrement;
        this.f52605c = str;
        this.f52604b = z5;
        if (andIncrement == Long.MAX_VALUE) {
            S s6 = ((C4390i0) c4384g0.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4378e0 c4378e0 = (C4378e0) obj;
        boolean z5 = c4378e0.f52604b;
        boolean z6 = this.f52604b;
        if (z6 != z5) {
            return !z6 ? 1 : -1;
        }
        long j10 = c4378e0.f52603a;
        long j11 = this.f52603a;
        if (j11 < j10) {
            return -1;
        }
        if (j11 > j10) {
            return 1;
        }
        S s6 = ((C4390i0) this.f52606d.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52429h.c(Long.valueOf(j11), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        S s6 = ((C4390i0) this.f52606d.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52428g.c(th2, this.f52605c);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4378e0(C4384g0 c4384g0, Callable callable, boolean z5) {
        super(callable);
        this.f52606d = c4384g0;
        Preconditions.checkNotNull("Task exception on worker thread");
        long andIncrement = C4384g0.f52631l.getAndIncrement();
        this.f52603a = andIncrement;
        this.f52605c = "Task exception on worker thread";
        this.f52604b = z5;
        if (andIncrement == Long.MAX_VALUE) {
            S s6 = ((C4390i0) c4384g0.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Tasks index overflow");
        }
    }
}
