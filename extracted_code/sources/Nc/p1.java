package nc;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class p1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f52782a;

    /* renamed from: b, reason: collision with root package name */
    public final long f52783b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Rh.J f52784c;

    public p1(Rh.J j10, long j11, long j12) {
        Objects.requireNonNull(j10);
        this.f52784c = j10;
        this.f52782a = j11;
        this.f52783b = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4384g0 c4384g0 = ((C4390i0) ((q1) this.f52784c.f14493c).f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new g3.n(23, this));
    }
}
